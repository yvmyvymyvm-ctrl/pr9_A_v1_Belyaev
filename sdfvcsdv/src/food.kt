class food (
        val name: String,
        var price: Double,
        var unit: String,
        var category: String,
        var quantity: Int,
        val expiry: String
        ) {
        fun info() = println("Товар: $name")
        fun cost() = println("Товар: $price")
        fun date() = println("Товар: $expiry")
}
