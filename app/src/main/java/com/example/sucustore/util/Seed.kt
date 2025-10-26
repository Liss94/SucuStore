package com.example.sucustore.util

import android.content.Context
import com.example.sucustore.data.db.AppDatabase
import com.example.sucustore.data.db.entity.Product
import com.example.sucustore.data.db.entity.User
import com.example.sucustore.data.prefs.AppPreferences
import com.example.sucustore.domain.model.UserRole
import kotlinx.coroutines.flow.first

object Seed {
    suspend fun runIfNeeded(context: Context) {
        val seeded = AppPreferences.seededFlow(context).first()
        if (seeded) return

        val db = AppDatabase.get(context)
        // Admin por defecto
        db.userDao().insert(
            User(email = "admin@sucustore.cl", password = "admin", name = "Admin", role = UserRole.ADMIN)
        )

        // Productos demo
        val products = listOf(
            Product(name="Echeveria Elegans", description="Suculenta roseta", price=3500.0, stock=10),
            Product(name="Haworthia Fasciata", description="Cebra", price=4500.0, stock=8),
            Product(name="Sedum Morganianum", description="Cola de burro", price=5000.0, stock=5)
        )
        products.forEach { db.productDao().upsert(it) }

        AppPreferences.setSeeded(context, true)
    }
}