package com.fox.client.module

import com.fox.client.FoxClient
import com.fox.client.render.RenderHandler

class ModuleManager {
    val modules = mutableListOf<Module>()
    val killAura = KillAura()
    val esp = ESP()
    
    fun register() {
        modules.add(killAura)
        modules.add(esp)
    }
    
    fun onTick() {
        modules.filter { it.enabled }.forEach { it.onTick() }
    }
    
    fun onRender() {
        if (esp.enabled) esp.onRender()
    }
}
