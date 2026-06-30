package com.example.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "staff")
data class StaffEntity(
    @PrimaryKey val id: String,
    val name: String,
    val role: String,
    val status: String,
    val timeInfo: String,
    val pay: String,
    val imageUrl: String
)

@Entity(tableName = "inventory")
data class InventoryEntity(
    @PrimaryKey val sku: String,
    val name: String,
    val supplier: String,
    val stock: Int,
    val maxStock: Int,
    val unit: String,
    val minStock: Int,
    val status: String,
    val daysToExpiry: Int
)

@Entity(tableName = "menu_items")
data class MenuItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val tags: String, // Comma separated
    val inStock: Boolean
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val id: String,
    val status: String,
    val timeStatus: String,
    val waitTime: String,
    val itemsJson: String, // Serialized JSON of items
    val totalAmount: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "customers")
data class CustomerEntity(
    @PrimaryKey val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val points: Int = 0
)

@Entity(tableName = "suppliers")
data class SupplierEntity(
    @PrimaryKey val id: String,
    val name: String,
    val contactPerson: String,
    val phone: String,
    val email: String,
    val status: String
)

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey val id: String,
    val category: String,
    val amount: Double,
    val date: Long,
    val description: String,
    val isRecurring: Boolean
)
