class PizzaMoscow(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
) {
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