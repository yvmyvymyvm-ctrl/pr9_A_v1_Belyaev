typealias baseitem = Product
typealias subitem = food

fun main() {
    var items = Array(3){ i ->
        print("Введите название: ")
        val inputname = readln()

        print("Введите цену: ")
        val inputprice = readln().toDouble()

        print("Введите единицы измерения: ")
        val inputunit = readln()

        print("Введите категорию: ")
        val inputcategory = readln()

        print("Введите колличество: ")
        val inputquantity = readln().toInt()

        print("Введите срок годности: ")
        val inputexpiry = readln()

        food(inputname, inputprice,inputunit, inputcategory, inputquantity, inputexpiry)
    }
    println("ИНФО НА СКЛАДЕ")
    for (item in items) {
        item.info()
        item.cost()
        item.date()
    }
    println("ПСЕВДОНИМЫ")
    val productobj: baseitem = Product("шкаф", 7500.0, "шт", "мебель", 2)
    val foodobj: subitem = food("торт", 800.0, "шт", "десерты", 1, "3 дня")
    println("базовый товар через псевдоним ${productobj.name}")
    println("товар с доп свойствами через псевдоним ${foodobj.name}")
}