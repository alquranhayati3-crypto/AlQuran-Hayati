package com.example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.db.AppDatabase
import com.example.db.RestaurantRepository
import com.example.db.InventoryEntity
import com.example.db.MenuItemEntity
import com.example.db.OrderEntity
import com.example.db.StaffEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RestaurantViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java, "restaurant-db"
    ).fallbackToDestructiveMigration().build()

    private val repository = RestaurantRepository(db.restaurantDao())

    val staff: StateFlow<List<StaffEntity>> = repository.allStaff
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val inventory: StateFlow<List<InventoryEntity>> = repository.allInventory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val menuItems: StateFlow<List<MenuItemEntity>> = repository.allMenuItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders: StateFlow<List<OrderEntity>> = repository.allOrders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addStaffMember(staff: StaffEntity) {
        viewModelScope.launch { repository.insertStaffMember(staff) }
    }

    fun removeStaffMember(id: String) {
        viewModelScope.launch { repository.deleteStaffMember(id) }
    }

    fun placeOrder(items: List<com.example.OrderItem>, totalAmount: Double) {
        viewModelScope.launch {
            val itemsJson = items.joinToString(";") { "${it.quantity}|${it.name}|${it.notes}" }
            val newOrder = OrderEntity(
                id = "ORD-" + (10000..99999).random(),
                status = "New",
                timeStatus = "NORMAL",
                waitTime = "00:00",
                itemsJson = itemsJson,
                totalAmount = totalAmount,
                timestamp = System.currentTimeMillis()
            )
            repository.dao.insertOrder(newOrder)
            // Here you would deduct inventory theoretically, but we would need to map MenuItem to Inventory items
        }
    }

    fun addInventory(inventoryEntity: InventoryEntity) {
        viewModelScope.launch {
            repository.dao.insertInventory(listOf(inventoryEntity))
        }
    }

    init {
        viewModelScope.launch {
            repository.populateInitialData()
        }
    }
}
