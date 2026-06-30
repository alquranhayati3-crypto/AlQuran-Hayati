package com.example.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        StaffEntity::class,
        InventoryEntity::class,
        MenuItemEntity::class,
        OrderEntity::class,
        CustomerEntity::class,
        SupplierEntity::class,
        ExpenseEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun restaurantDao(): RestaurantDao
}
