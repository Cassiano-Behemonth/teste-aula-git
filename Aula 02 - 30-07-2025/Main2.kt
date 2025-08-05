fun main(){

    /*val nome: String = "Jorge"
    val sobrenome: String? = null
    println("$nome $sobrenome")*/

    var idade = readLine() ?: "0"
    // var novaidade = idade.toIntOrNull()?.plus(5)
    var novaidade = idade.toIntOrNull() ?: + 5

    print(novaidade)

    /*if(idade != null){
        var novaidade = idade.toInt() + 5
    }*/


}