abstract class PizzaCity(
    val neapolitanPizzaPrice: Double, val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double, val tyroleanPizzaPrice: Double,
) {
    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0

    var totalDiscount = 0.0
    var totalCoffeeRevenue = 0.0
    var checkPhotosCount = 0
    var coffeeCount = 0

    var sauce1Count = 0
    var sauce2Count = 0
    var sauce1Revenue = 0.0
    var sauce2Revenue = 0.0

    abstract fun neapolitanPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()

    fun showStatistics(){
        println("\n=== ПИЦЦЫ ПРОДАНО ===")
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        val money = neapolitanPizzaCount * neapolitanPizzaPrice + romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice + tyroleanPizzaCount * tyroleanPizzaPrice
        val totalRevenue = money + totalCoffeeRevenue - totalDiscount

        println("\n=== ВЫРУЧКА ===")
        println("Выручка от пиццы: $money")
        if (this is Drink) {
            println("Выручка от кофе: $totalCoffeeRevenue")
        }
        if (this is Sauce) {
            println("Выручка от Барбекю соуса: $sauce1Revenue")
            println("Выручка от Чесночного соуса: $sauce2Revenue")
        }
        if (this is CheckPhoto) {
            println("Общая сумма скидок: $totalDiscount")
        }
        println("ИТОГО заработано: $totalRevenue")

        println("\n=== ДОП. УСЛУГИ ===")
        if (this is CheckPhoto) {
            println("Показано чеков: $checkPhotosCount")
        }
        if (this is Drink) {
            println("Продано кофе: $coffeeCount")
        }
        if (this is Sauce) {
            println("Продано Барбекю соусов: $sauce1Count")
            println("Продано Чесночных соусов: $sauce2Count")
        }
    }
    fun addCheckPhoto(){
        checkPhotosCount++
    }
    fun addDiscount(amount: Double){
        totalDiscount += amount
    }
    fun addCoffeeRevenue(amount: Double) {
        coffeeCount++
        totalCoffeeRevenue += amount
    }
    fun addSauce1Revenue(amount: Double) {
        sauce1Count++
        sauce1Revenue += amount
    }
    fun addSauce2Revenue(amount: Double) {
        sauce2Count++
        sauce2Revenue += amount
    }
   }
