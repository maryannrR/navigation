package com.helio.model

import androidx.room.Entity
import androidx.room.PrimaryKey

class Product {
    @Entity(tableName = "products")
    data class Product(
        @PrimaryKey(autoGenerate = true) val id: Long = 0,
        val name: String,
        val price: Double
    )
}