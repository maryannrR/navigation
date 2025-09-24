package com.helio.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.helio.model.Product

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY id DESC")
    fun getAll(): LiveData<List<Product>> {
        return TODO("Provide the return value")
    }


    @Insert
    suspend fun insert(product: Product): Long {
        return TODO("Provide the return value")
    }
}