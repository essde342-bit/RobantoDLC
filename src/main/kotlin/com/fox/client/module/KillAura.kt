package com.fox.client.module

import net.minecraft.client.MinecraftClient
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.mob.Monster
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.util.Hand
import net.minecraft.util.math.Box

class KillAura : Module("KillAura", Category.COMBAT) {
    var onlyCrits = true
    var range = 4.0
    
    override fun onEnable() {}
    override fun onDisable() {}
    
    override fun onTick() {
        val client = MinecraftClient.getInstance()
        val player = client.player ?: return
        val world = client.world ?: return
        
        val entities = world.entities.filter { 
            it is LivingEntity && it != player && it.isAlive && 
            player.distanceTo(it) <= range &&
            (it is Monster || it is PlayerEntity)
        }.sortedBy { player.distanceTo(it) }
        
        for (entity in entities) {
            if (onlyCrits && !canCrit(player)) continue
            
            player.attack(entity)
            player.swingHand(Hand.MAIN_HAND)
            break
        }
    }
    
    private fun canCrit(player: PlayerEntity): Boolean {
        return player.fallDistance > 0.0f && 
               !player.isOnGround && 
               !player.isClimbing && 
               !player.isTouchingWater &&
               !player.hasVehicle()
    }
}
