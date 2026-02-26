class Propina{
    var consumo : Double = 0.0
    var propina : Double = 0.0
    fun calcularPropina(): Double{
        if (consumo >= 1000.0){
            propina = consumo * 0.15
            return propina
        }else if(consumo >= 500 && propina <= 999){
            propina = consumo * 0.10
            return propina
        }else if (propina <= 500) {
            propina = consumo * 0.05
            return propina
        }else{
            propina = consumo
            return propina
        }
    }
    fun totalConPropina(): Double{
        var total = consumo + propina
        return total
    }
}
fun main() {
    val cuenta = Propina()
    cuenta.consumo = 800.0
    println(cuenta.calcularPropina())   // 80.0
    println(cuenta.totalConPropina())   // 880.0
}