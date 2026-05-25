 class Product (
    val name: String,
    var price: Double,
    var unit: String,
    var category: String,
    var quantity: Int
    ) {
    var sp: Double = price
    set(value) {
        if (value >= 0) field = value
        else println("Ошибка: цена $name не может быть отрицатеьной")
    }
}