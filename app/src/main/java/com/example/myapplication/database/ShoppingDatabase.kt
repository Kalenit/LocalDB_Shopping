package com.example.myapplication.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication.dao.ShoppingItemDAO
import com.example.myapplication.entites.ShoppingItem

@Database(entities = [ShoppingItem::class], version = 1)
abstract class ShoppingDatabase: RoomDatabase() {
    abstract fun shoppingItemDao(): ShoppingItemDAO
}