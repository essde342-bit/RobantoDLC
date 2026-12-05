package com.fox.client.module

abstract class Module(val name: String, val category: Category) {
    var enabled = false
    
    abstract fun onEnable()
    abstract fun onDisable()
    abstract fun onTick()
    
    fun toggle() {
        enabled = !enabled
        if (enabled) onEnable() else onDisable()
    }
    
    enum class Category {
        COMBAT, RENDER, MISC
    }
}
