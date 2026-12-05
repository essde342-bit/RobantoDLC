package com.fox.client.render

import com.fox.client.FoxClient
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents

object RenderHandler {
    fun register() {
        WorldRenderEvents.AFTER_ENTITIES.register { context ->
            FoxClient.MODULE_MANAGER.onRender()
        }
    }
}
