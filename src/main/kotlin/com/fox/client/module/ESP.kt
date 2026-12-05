package com.fox.client.module

import com.fox.client.render.RenderUtils
import net.minecraft.client.MinecraftClient
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.mob.Monster
import net.minecraft.entity.player.PlayerEntity

class ESP : Module("ESP", Category.RENDER) {
    var boxESP = true
    var skeletonESP = true
    
    override fun onEnable() {}
    override fun onDisable() {}
    override fun onTick() {}
    
    fun onRender() {
        val client = MinecraftClient.getInstance()
        val world = client.world ?: return
        val player = client.player ?: return
        
        world.entities.filter { 
            it is LivingEntity && it != player && it.isAlive &&
            (it is Monster || it is PlayerEntity)
        }.forEach { entity ->
            if (boxESP) {
                RenderUtils.drawBox(entity.boundingBox, 1.0f, 0.0f, 0.0f, 0.5f)
            }
            if (skeletonESP && entity is LivingEntity) {
                RenderUtils.drawSkeleton(entity, 1.0f, 0.0f, 0.0f, 1.0f)
            }
        }
    }
}
