class PizzaPiter(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
),Drink {
    private val coffeePrice = 200.0
    override fun drinkSale() {
        println("Желаете взять кофе?")
        println("1. Да\n2. Нет")
        addCoffeeRevenue(coffeePrice)
        if (readln() == "1") println("К оплате 200 рублей.")
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Благодарим за покупку неаполитанской пиццы в Санкт-Петербурге!")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Благодарим за покупку римской пиццы в Санкт-Петербурге!")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Благодарим за покупку сицилийской пиццы в Санкт-Петербурге!")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Благодарим за покупку тирольской пиццы в Санкт-Петербурге!")
    }
}