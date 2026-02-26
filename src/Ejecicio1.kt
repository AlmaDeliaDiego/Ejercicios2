class Calculadora_descuentos{
    var montoi:Double = 0.0
    var montoD:Double = 0.0
    fun calcular_descuento():Double{
        if(montoi >= 3000.0) {
            montoD = montoi * 0.20
            return montoD
        }else if(montoi > 1000.0 && montoi < 2999.0){
            montoD = montoi * 0.10
            return montoD
        }else{
            return montoD
        }
    }
    fun total_a_Pagar():Double{
        var monto_total = montoi - montoD
        return monto_total
    }
}
fun main() {
    val d = Calculadora_descuentos()
    d.montoi = 3200.0
    println(d.calcular_descuento()) // 640.0
    println(d.total_a_Pagar())       // 2560.0
}
