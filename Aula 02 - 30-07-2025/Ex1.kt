fun main() {

    /*print("Texto: ")
    val texto = readLine() ?: ""

    print("Inicio: ")
    val inicio = readLine()?.toIntOrNull() ?: 0

    print("Fim: ")
    val fim = readLine()?.toInt() ?: texto.length

    print("Substring: " + texto.substring(inicio, fim))*/

    print("Texto: ")
    val texto = readLine() ?: ""

    print("Inicio: ")
    val inicio = readLine()?.toIntOrNull()

    print("Fim: ")
    val fim = readLine()?.toInt()

    if(inicio != null && fim != null){
        print("Substring: " + texto.substring(inicio, fim))
    }else{
        print("Erro...")
    }


}