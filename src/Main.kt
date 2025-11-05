import kotlin.system.exitProcess

fun main(){
    val pizzaPiter = PizzaPiter(
        175.0, 241.5,
        167.5, 215.0
    )
    val pizzaMoscow = PizzaMoscow(
        175.0, 241.5,
        167.5, 215.0
    )

    println("Добро пожаловать! Выберите город:")
    println("1. Москва\n2. Санкт-Петербург\n")

    val city = readln()
    if (city=="1"){
       currentPizzaCity = pizzaMoscow
    } else if (city=="2"){
        currentPizzaCity = pizzaPiter
    } else {
        println("!ОШИБКА!")
        exitProcess(1)
    }
    println("Выберите пиццу:")
    println("1. Неаполитанская пица\n2.")
    val pizza = readln()
    when (pizza){
        "1" -> currentPizzaCity.neapolitanPizzaSale()
}