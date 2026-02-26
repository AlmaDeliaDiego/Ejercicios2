class Evaluador{
    var calificacion: Int = 0
    fun resultado(): String{
        if (calificacion == 10){
            return "Tu calificacion es: $calificacion Excelente"
        }else if(calificacion == 8 || calificacion == 9){
            return "Tu calificacion es: $calificacion Bueno"
        }else if(calificacion == 6 || calificacion == 7){
            return "Tu calificacion es: $calificacion Suficiente"
        }else{
            return "Tu calificacion es: $calificacion Reprovado"
        }
    }
}
fun main() {
    val eval = Evaluador()
    eval.calificacion = 8
    println(eval.resultado()) // Bueno
}
