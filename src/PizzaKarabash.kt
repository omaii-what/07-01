class PizzaKarabash (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto, Drink, Sauce {

    private val discountAmount = 50.0
    private val coffeePrice = 200.0
    private val sauce1Price = 65.0  // Соус Барбекю
    private val sauce2Price = 60.0  // Соус Чесночный

    override fun showCheckPhoto() {
        println("Сфотографировать чек?")
        println("1. Да\n2. Нет")
        if (readln() == "1") {
            addCheckPhoto()
            addDiscount(discountAmount)
            println("Предоставлена скидка 50 рублей.")
        }
    }

    override fun drinkSale() {
        println("Желаете взять кофе?")
        println("1. Да\n2. Нет")
        if (readln() == "1") {
            addCoffeeRevenue(coffeePrice)
            println("К оплате 200 рублей.")
        }
    }

    override fun offerSauce() {
        println("Желаете добавить соус к пицце?")
        println("1. Барбекю ($sauce1Price руб.)\n2. Чесночный ($sauce2Price руб.)\n3. Нет, спасибо")
        when (readln()) {
            "1" -> {
                addSauce1Revenue(sauce1Price)
                println("Добавлен соус Барбекю за $sauce1Price рублей.")
            }
            "2" -> {
                addSauce2Revenue(sauce2Price)
                println("Добавлен соус Чесночный за $sauce2Price рублей.")
            }
            "3" -> println("Соус не добавлен.")
            else -> println("Неверный выбор, соус не добавлен.")
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Благодарим за покупку неаполитанской пиццы в Карабаше!")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Благодарим за покупку римской пиццы в Карабаше!")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Благодарим за покупку сицилийской пиццы в Карабаше!")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Благодарим за покупку тирольской пиццы в Карабаше!")
    }
}