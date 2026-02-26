class ValidadorEdad{
    var edad : Int = 0
    fun categoria(): String{
        if (edad < 18){
            return "Eres menor de edad"
        }else if (edad >= 18 && edad <= 64){
            return "Eres Adulto"
        }else if (edad >= 65){
            return "Adulto mayor"
        }else{
            return "error"
        }
    }
}
fun main() {
    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria()) // Adulto mayor
}
