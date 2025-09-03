fun main(){
    var x = 5
    var y = 3
    val resultado = ((x++ + --y) * 2 + (x % 2) * y--) / (++x - y)

    println("Resultado: $resultado | x = $x | y = $y")
}