class PizzaPiter(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
) {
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