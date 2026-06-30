package com.example

data class StaffMember(
    val id: String,
    val name: String,
    val role: String,
    val status: String, // "Present", "Late", "Absent"
    val timeInfo: String,
    val pay: String,
    val imageUrl: String
)

data class InventoryItem(
    val sku: String,
    val name: String,
    val supplier: String,
    val stock: Int,
    val maxStock: Int,
    val unit: String,
    val minStock: Int,
    val status: String, // "Critical", "Warning", "Healthy"
    val daysToExpiry: Int
)

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val category: String, // "Hot Meals", "Beverages", "Snacks"
    val tags: List<String> = emptyList(),
    val inStock: Boolean = true
)

data class Order(
    val id: String,
    val status: String, // "New", "Preparing", "Ready", "Completed"
    val timeStatus: String, // "URGENT", "NORMAL"
    val waitTime: String,
    val items: List<OrderItem>
)

data class OrderItem(
    val quantity: Int,
    val name: String,
    val notes: String = ""
)

object MockData {
    val staff = listOf(
        StaffMember("EMP-00124", "Marcus Chen", "Head Chef", "Present", "07:55 AM - Now", "$1,240.50", "https://lh3.googleusercontent.com/aida-public/AB6AXuB6tgmpApsVG__yNbcs2PKNw4t32JFz9U0XyTFXUfbOg0cyWAJ1YWjYJILt59bup97He-7Zi7XeMGzXwFQqMsirzFV3kOIsfnHX4IuQlRhbxU8ZwpWvn0QoV2flLrCTsTJsK1JDWUkeTv94zEVSwdd7iIqc2h8VkD6MfRMMEvF-8X9uRz8VDTHE3fJ8CVVwLpywcHpT7mRbRc8Zwsc0dsbVwfhgCbZ_Ml6Wp68JTzP7PHsL0LH3Axo0W_Eo99JrGMfgUnjM4ShKew"),
        StaffMember("EMP-00128", "Sarah Jenkins", "POS Operator", "Late", "09:12 AM - Now", "$842.20", "https://lh3.googleusercontent.com/aida-public/AB6AXuCR9wsy-UmEBNp03LEuWkw-m6LtZbkBkCnWDLKCObeTIrAIQUFLYcN35rwN85K_jZvgMKTt7zZSAunkAzYv0vOR3CS98-dJlW6CB2xx57905EcUc__avHBZXagKP7NQ0_jKXTPKPlTW3-nfqfFypPTF8LF1_UpemaS_WFx1GRN_oD7qbSv9VmaI_68SPMOs3xg6pujPD2q5opLEP_d8UA6Sc5vQ5seH1Ggrh48oHdguxfKdsQw5egim6Od-Ry1LrTwUCAhNKLtPQQ"),
        StaffMember("EMP-00130", "David Okafor", "Sous Chef", "Absent", "-- : --", "$1,012.00", "https://lh3.googleusercontent.com/aida-public/AB6AXuAFUo4y_ib127wgiTTW0zazJqe7bYM-95RqWguZQVjALHNdWzW-9niWFJWmFqqQCxIIAZ_WbVXYAvu4bBpkaGIxWRyT-6EahQvc8BCz9Nzbvy-xkIsCTCoxZ6SMubV1_eS-MiRGMY6Ip81ehlWUJKzxBCnHF43xjtaSt18eqDZ10NBiYqeO_DLYXXcQ19YdvQAaSImsIUFP3xjWYPWj6FiGwxnSiToqjlE3VLIwdt3E5kzKdyrWXUSvboglFWlemTOoemNq1SD7vQ")
    )

    val inventory = listOf(
        InventoryItem("EG-001", "Free-Range Eggs", "FarmDirect Co.", 12, 100, "trays", 20, "Critical", 14),
        InventoryItem("MK-011", "Fresh Milk (Whole)", "Dairy Valley", 40, 50, "gal", 15, "Warning", 2),
        InventoryItem("QN-042", "Organic Quinoa", "WholeFoods Dist.", 85, 100, "kg", 30, "Healthy", 180)
    )

    val menuItems = listOf(
        MenuItem("MI-1", "Classic Old Tree Burger", 8.50, "https://lh3.googleusercontent.com/aida-public/AB6AXuA0sW-vQM3_ae2x9J0Y8ua7TR4XM-C_EQrk7KSMe3wD7tq0gxOI121xijU7Nx1SLr_DHOFa0sHoOM8RyKGeesWfPcvJXgQxswrPoAMNLrlsLtb6qJfdRqlUuIKk-YxAdy2cHmL6pu9WCiRGNVtV4TFyPqAqzzDl3WmkNEl0Dk_5C18eE7kjy6DpwungR4llWbgcQBUmrUKHbX7_-MfPbhbXhSXg3aJwFUCMLkon7Bqlq-cCj5cFYxi19M0tTeHiZLAKZHiKRulkRA", "Hot Meals"),
        MenuItem("MI-2", "Spicy Miso Ramen", 12.00, "https://lh3.googleusercontent.com/aida-public/AB6AXuBoDrfvm9QEmeGkPNBaCkbpl1HdHm1ISVLv7IcuAEs0_zeorDkX19olSEJOsTdym7NMmlC4XiwGNaMUvcMo_nXNU_BuK1atfCeKCQGDtxZVn-FtfN7I_BCGltxqAAEDCjTqGqx_MMCe1GbDiMWfcDxM-izHL74UBy-MpP64cAil1whq-P87vuUBnbJl-txkbcb9JtymoDNB7ptz4jJN7RRZJAcJW3YmqPdgJoTIjYD-AlrDLZbTdIL31HxVrk8DRtOZ-g8rI89n5A", "Hot Meals", listOf("Vegan")),
        MenuItem("MI-3", "Pepperoni Slice", 3.50, "", "Hot Meals"),
        MenuItem("MI-4", "Giant Choc Cookie", 2.50, "https://lh3.googleusercontent.com/aida-public/AB6AXuB1gXAJITwaAH1LXnyJLB41kBbCR2eUmYhviO5rNiZ0IQGupg4jB6XKUPgPeeKaZsOyF2kPDO_vhnEW3LJLO6-jlgvwQntMLhPKxmk0c_D7uBQDJiCy5_0PNixZOSuXukEw1IgXFMQ61We_BRb9YjN9Ts5tit4Puvm6Z64it1cRZjdCCuylfS4AjGnt_3HaaI1Riyb9mjVX23rRsGSLzCBJpoH4i_eySERXueDzNTizHGGZSCa6HHnJazF0Uicw6dSFhfJ_-f2rpg", "Snacks", inStock = false)
    )

    val kitchenOrders = listOf(
        Order("1042", "New", "URGENT", "08:45", listOf(
            OrderItem(1, "Double Smash Burger", "NO ONION, Extra Pickles"),
            OrderItem(2, "Truffle Fries")
        )),
        Order("1044", "New", "NORMAL", "02:15", listOf(
            OrderItem(1, "Caesar Salad", "Dressing on side")
        )),
        Order("1038", "Preparing", "NORMAL", "12:30", listOf(
            OrderItem(1, "Pepperoni Pizza", "Extra Crispy")
        )),
        Order("1035", "Ready", "NORMAL", "15:20", listOf(
            OrderItem(2, "Vegan Bowl")
        ))
    )
}
