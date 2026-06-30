package com.example.db

import kotlinx.coroutines.flow.Flow

class RestaurantRepository(val dao: RestaurantDao) {
    val allStaff: Flow<List<StaffEntity>> = dao.getAllStaff()
    val allInventory: Flow<List<InventoryEntity>> = dao.getAllInventory()
    val allMenuItems: Flow<List<MenuItemEntity>> = dao.getAllMenuItems()
    val allOrders: Flow<List<OrderEntity>> = dao.getAllOrders()

    suspend fun insertStaffMember(staff: StaffEntity) = dao.insertStaffMember(staff)
    suspend fun deleteStaffMember(id: String) = dao.deleteStaffMember(id)

    suspend fun populateInitialData() {
        if (dao.getStaffCount() == 0) {
            dao.insertStaff(com.example.MockData.staff.map {
                StaffEntity(it.id, it.name, it.role, it.status, it.timeInfo, it.pay, it.imageUrl)
            })
            dao.insertInventory(com.example.MockData.inventory.map {
                InventoryEntity(it.sku, it.name, it.supplier, it.stock, it.maxStock, it.unit, it.minStock, it.status, it.daysToExpiry)
            })
            dao.insertMenuItems(com.example.MockData.menuItems.map {
                MenuItemEntity(it.id, it.name, it.price, it.imageUrl, it.category, it.tags.joinToString(","), it.inStock)
            })
            dao.insertOrders(com.example.MockData.kitchenOrders.map {
                val itemsJson = it.items.joinToString(";") { item -> "${item.quantity}|${item.name}|${item.notes}" }
                OrderEntity(it.id, it.status, it.timeStatus, it.waitTime, itemsJson)
            })
        }
    }
}
