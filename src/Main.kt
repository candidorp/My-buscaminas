fun main(){
    val buscaMinas = BuscaMinas(10, 10)
    val interfazGrafica = InterfazGrafica(buscaMinas.filas, buscaMinas.columnas)
    var coordenadas = interfazGrafica.recibirCoordenada()
    while(buscaMinas.mapaNumerico[coordenadas.first][coordenadas.second] != 9 ) {
        interfazGrafica.revelar(coordenadas.first, coordenadas.second, buscaMinas.mapaNumerico)
        interfazGrafica.dibujar()
        coordenadas = interfazGrafica.recibirCoordenada()
    }
}