package com.example.sucustore.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.sucustore.data.db.dao.*
import com.example.sucustore.data.db.entity.*

@Database(
    entities = [
        User::class,
        Product::class,
        CartItem::class,
        Order::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
}