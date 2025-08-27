fun main(){
    val x: Int = 10
    val y: Double = 3.0
    val resultado = x.toDouble()/y
    println(resultado)

    val resultadoArredondado = String.format("%.2f", resultado)
    println("Resultado arredondado: $resultadoArredondado")
}