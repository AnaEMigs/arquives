import kotlin.math.round
import kotlin.math.roundToInt

fun main (){
    val valor = 7.56

    val arredondadoDouble = round(valor)
    println(arredondadoDouble)

    val arredondadoInt = valor.roundToInt()
    println(arredondadoInt)
}