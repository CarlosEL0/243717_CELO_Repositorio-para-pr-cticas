package electrodomesticos

fun main() {
    val electrodomesticos = arrayOfNulls<Electrodomestico>(10)
    
    electrodomesticos[0] = Electrodomestico(200.0, 20.0, 'C', "negro")
    electrodomesticos[1] = Lavadora(150.0, 40.0)
    electrodomesticos[2] = Television(500.0, 25.0, 'A', "rojo", 55, true)
    electrodomesticos[3] = Electrodomestico()
    electrodomesticos[4] = Lavadora(400.0, 85.0, 'B', "gris", 40.0)
    electrodomesticos[5] = Television(300.0, 15.0)
    electrodomesticos[6] = Electrodomestico(120.0, 10.0, 'F', "azul")
    electrodomesticos[7] = Television(700.0, 30.0, 'D', "negro", 42, false)
    electrodomesticos[8] = Lavadora()
    electrodomesticos[9] = Television(250.0, 12.0, 'E', "blanco", 32, true)
    
    var sumaElectrodomesticos = 0.0
    var sumaLavadoras = 0.0
    var sumaTelevisiones = 0.0
    
    for (electrodomestico in electrodomesticos) {
        electrodomestico?.let {
            val precioFinal = it.precioFinal()
            
            when (it) {
                is Lavadora -> sumaLavadoras += precioFinal
                is Television -> sumaTelevisiones += precioFinal
            }
            sumaElectrodomesticos += precioFinal
        }
    }
    
    println("Resultados finales:")
    println("Precio total de Lavadoras: $sumaLavadoras €")
    println("Precio total de Televisiones: $sumaTelevisiones €")
    println("----------------------------------------")
    println("Precio total de todos los Electrodomésticos: $sumaElectrodomesticos €")
}
