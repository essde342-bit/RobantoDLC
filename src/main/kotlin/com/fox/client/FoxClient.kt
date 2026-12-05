package com.fox.client

import com.fox.client.module.ModuleManager
import com.fox.client.gui.ClickGui
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import org.lwjgl.glfw.GLFW

object FoxClient : ClientModInitializer {
    val MODULE_MANAGER = ModuleManager()
    val CLICK_GUI = ClickGui()
    
    private var menuKey: KeyBinding? = null
    
    override fun onInitializeClient() {
        println("Fox Client initialized, блять!")
        
        MODULE_MANAGER.register()
        
        menuKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.foxclient.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.foxclient.general"
            )
        )
        
        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (menuKey?.wasPressed() == true) {
                client.setScreen(CLICK_GUI)
            }
            MODULE_MANAGER.onTick()
        }
    }
}
