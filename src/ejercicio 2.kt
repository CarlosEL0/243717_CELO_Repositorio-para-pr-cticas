fun main (args: Array<String>) {
    fun analizarDatos (distancia: Double, disponible: String){
        when {
            distancia <= 0.5 && disponible == "si" -> println("Listo para iniciar recorrido")
            distancia <= 0.5 && disponible == "no" -> println("Conductor cercano, pero no disponible")
            distancia > 0.5 && disponible == "si" -> println("Conductor disponible pero muy lejos, aplicarán tarifas más altas")
            distancia > 0.5 && disponible == "no" -> println("No hay conductor disponible")
        }
    }

    fun pedirDatos(): String{
        println("ingresa la distancia km")
        var distancia: Double = readLine()!!.toDouble();

        println("esta disponible? (si/no)")
        val disponible: String = readLine()!!

        analizarDatos(distancia, disponible)

        println("desea hacer otro recorrido? (si/no)")
        val otro: String = readLine()!!

        return otro;
    }

    do {

        val otro = pedirDatos()

    }while(otro == "si");
}