import kotlin.system.exitProcess

fun main() {
    val pizzaPiter = PizzaPiter(
        175.0, 241.5,
        167.5, 215.0
    )
    val pizzaMoscow = PizzaMoscow(
        215.0, 250.5,
        180.5, 240.0
    )
    val pizzaKarabash = PizzaKarabash(
        220.0, 235.5,
        170.5, 215.0
    )
    var currentPizzaCity: PizzaCity

    while (true) {
        println("Добро пожаловать! Выберите город:")
        println("1. Москва\n2. Санкт-Петербург\n3. Карабаш\n\n0. Выход из программы")

        currentPizzaCity = when (readln()) {
            "1" -> pizzaMoscow
            "2" -> pizzaPiter
            "3" -> pizzaKarabash
            "0" -> break
            else -> {
                println("!!! ОШИБКА !!! ВВЕДИТЕ ВЕРНОЕ ЗНАЧЕНИЕ !!!")
                continue
            }
        }
        println("Выберите пиццу:")
        println("1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n\n0. Показать статистику")
        when (readln()) {
            "1" -> {
                currentPizzaCity.neapolitanPizzaSale()
                selectAddService(currentPizzaCity)
            }
            "2" -> {
                currentPizzaCity.romanPizzaSale()
                selectAddService(currentPizzaCity)
            }
            "3" -> {
                currentPizzaCity.sicilianPizzaSale()
                selectAddService(currentPizzaCity)
            }
            "4" -> {
                currentPizzaCity.tyroleanPizzaSale()
                selectAddService(currentPizzaCity)
            }
            "0" ->
                currentPizzaCity.showStatistics()
            else -> {
                println("!!! ОШИБКА !!! ВВЕДИТЕ ВЕРНОЕ ЗНАЧЕНИЕ !!!")
                exitProcess(1)
            }
        }
    }
}

fun selectAddService(currentPizzaCity: PizzaCity){
    if (currentPizzaCity is CheckPhoto) {
        currentPizzaCity.showCheckPhoto()
    }
    if (currentPizzaCity is Drink) {
        currentPizzaCity.drinkSale()
    }
    if (currentPizzaCity is Sauce) {
        currentPizzaCity.offerSauce()
    }
}