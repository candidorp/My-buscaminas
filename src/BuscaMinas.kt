class BuscaMinas(val filas: Int, val columnas: Int, val numeroBombas: Int = 15){
    val bombas = Array(filas){ BooleanArray(columnas) }
    val mapaNumerico = Array(filas){ IntArray(columnas) }

    init {
        insertarBombas()
        for(i in mapaNumerico.indices){
            for(j in mapaNumerico[i].indices){
                if(bombas[i][j]){
                    mapaNumerico[i][j] = 9
                }else{
                    mapaNumerico[i][j] = bombasVecinas(i,j)
                }
            }
        }
    }

    fun insertarBombas(){
        var colocadas = 0
        while(colocadas < numeroBombas){
            val f = (0 until filas).random()
            val c = (0 until columnas).random()
            if(!bombas[f][c]){
                bombas[f][c] = true
                colocadas++
            }else{
                continue
            }
        }
    }

    fun esBomba(i: Int, j: Int): Boolean{
        return bombas[i][j]
    }

    fun bombasVecinas(i: Int, j: Int): Int{
        var num = 0
        for(fila in i-1..i+1){
            if(fila !in bombas.indices) continue
            for(col in j-1..j+1){
                if(col !in bombas[fila].indices || (fila==i && col==j)) continue
                if(bombas[fila][col]){
                    num++
                }
            }
        }
        return num
    }
}
