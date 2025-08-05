fun main(){

    print("Palavra: ")
    val palavra = readLine() ?: ""

    val invertido = palavra.reversed()

    if(palavra.lowercase() == invertido.lowercase()){
        print("Sim")
    }else {
        print("Não")
    }

}