class InterfazGrafica(val filas: Int, val columnas: Int){

    val gris =  "\u001B[37m"
    val verde = "\u001B[32m"
    val azul = "\u001B[36m"
    val morado = "\u001B[35m"
    val amarillo = "\u001B[33m"
    val rojo = "\u001B[31m"
    val reset = "\u001B[0m"

    var tablero = Array(filas){ Array(columnas){ "${gris}*${reset}" } }

    fun recibirCoordenada(): Pair<Int, Int>{
        val input = readln().split(" ").map { it.toInt() }
        return Pair(input[0], input[1])
    }

    fun revelar(i: Int, j: Int, numericArray: Array<IntArray>): Array<Array<String>>{
        if(i !in numericArray.indices || j !in numericArray[i].indices){
            return tablero
        }
        if(tablero[i][j] != "${gris}*${reset}"){
            return tablero
        }
        val valor = numericArray[i][j]
        if(numericArray[i][j] != 0){
            tablero[i][j] = valor.toString()
            return tablero
        }
        tablero[i][j] = valor.toString()
        for(f in i-1..i+1){
            for(c in j-1..j+1){
                revelar(f, c, numericArray)
            }
        }
        return tablero
    }

    fun dibujar(){
        println()
        for(i in tablero.indices){
            for(j in tablero[i].indices){
                when{
                    tablero[i][j] == "0" -> print("${verde}0${reset}  ")
                    tablero[i][j] == "1" -> print("${azul}1${reset}  ")
                    tablero[i][j] == "2" -> print("${morado}2${reset}  ")
                    tablero[i][j] == "3" -> print("${amarillo}3${reset}  ")
                    tablero[i][j] == "4" -> print("${rojo}4${reset}  ")
                    tablero[i][j] == "5" -> print("${rojo}4${reset}  ")
                    tablero[i][j] == "6" -> print("${rojo}4${reset}  ")
                    tablero[i][j] == "7" -> print("${rojo}4${reset}  ")
                    tablero[i][j] == "8" -> print("${rojo}4${reset}  ")
                    else -> print("${tablero[i][j]}  ")
                }
            }
            println()
        }
        println()
    }
}