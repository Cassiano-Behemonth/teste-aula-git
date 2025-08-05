import kotlin.math.roundToInt

fun main() {

    val x = 10
    val y = 20

    //private float idade = 10.5f;
    var idade: Float = 10.5f
    idade = 10.0f

    val soma: Float = (x + y).toFloat()
    val outra: Int = (soma + 1).roundToInt()

    println("Soma: " + soma)
    println("Soma: $soma")

    val nome: String = "Roberto"
    val sobre: String = "Silva"

    var msg = "Ola $nome $sobre, bem vindo..."
    val msg2 = "Ola "+ nome + sobre + "bem vindo..."
    val primeiro: Char = msg[6]
    println(primeiro)
    println(msg.length)
    println(msg.substring(5, 15))

    msg = msg.replace("Silva", "Pereira")
    println(msg)

    val palavras = msg.split(",")
    println(palavras)



}