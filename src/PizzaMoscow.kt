class PizzaMoscow(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto {
    private val discountAmount = 50.0
    override fun showCheckPhoto() {
        println("Сфотографировать чек?")
        println("1. Да\n2. Нет")
        if (readln() == "1")
            this.addCheckPhoto()
            this.addDiscount(discountAmount)
            println("Предоставлена скидка 50 рублей.")
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Благодарим за покупку неаполитанской пиццы в Москве!")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Благодарим за покупку римской пиццы в Москве!")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Благодарим за покупку сицилийской пиццы в Москве!")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Благодарим за покупку тирольской пиццы в Москве!")
    }
}