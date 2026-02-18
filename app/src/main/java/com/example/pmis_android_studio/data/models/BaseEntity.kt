package com.example.pmis_android_studio.data.models

import java.util.UUID

class BaseEntity {
    open class BaseEntity(
        val id: String = UUID.randomUUID().toString(),
        val createdAt: Long = System.currentTimeMillis(),
        var updatedAt: Long = System.currentTimeMillis())
}