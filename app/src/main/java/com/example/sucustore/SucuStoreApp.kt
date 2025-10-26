package com.example.sucustore

import android.app.Application
import androidx.room.Room
import com.example.sucustore.data.db.AppDatabase

class SucuStoreApp : Application() {

    companion object {
        lateinit var database: AppDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()

        // 🧱 Inicializa la base de datos Room
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "sucustore_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}