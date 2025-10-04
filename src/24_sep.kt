import kotlin.math.*

fun main(args: Array<String>){

    println("hagamos una chicharronera")

    println("ingrese el valor de a")
    var a = readLine()!!.toDouble()
    println("ingrese el valor de b")
    var b = readLine()!!.toDouble()
    println("ingrese el valor de c")
    var c = readLine()!!.toDouble()

    val ecuacion = Raices (a, b, c)

    ecuacion.calcular()
}

class Raices(val a: Double, val b: Double, val c: Double){

        public fun obtenerRaices(){

            val discriminante = getDiscriminante()
            val solucion1 = (-b + sqrt(discriminante)) / (2 * a)
            val solucion2 = (-b - sqrt(discriminante)) / (2 * a)

            println("La ecuación tiene dos soluciones:")
            println("Solución 1: $solucion1")
            println("Solución 2: $solucion2")

        }

        public fun obtenerRaiz(){

            val solucion = -b / (2 * a)
            println("La ecuación tiene una única solución: $solucion")

        }

        public fun getDiscriminante(): Double{

            return b.pow(2) - (4 * a * c)

        }

        public fun tieneRaices(): Boolean{
            // Tiene dos soluciones cuando el discriminante es mayor o igual que 0
            return getDiscriminante() >= 0
        }

        public fun tieneRaiz(): Boolean{
            // Tiene una única solución cuando el discriminante es igual a 0
            return getDiscriminante() == 0.0
        }

        public fun calcular(){
            // Evalúa qué tipo de solución tiene la ecuación
            when {
                tieneRaiz() -> {
                    // Discriminante = 0, una única solución
                    obtenerRaiz()
                }
                tieneRaices() -> {
                    // Discriminante > 0, dos soluciones
                    obtenerRaices()
                }
                else -> {
                    // Discriminante < 0, no hay soluciones reales
                    println("La ecuación no tiene soluciones reales (el discriminante es negativo: ${getDiscriminante()})")
                }
            }
        }
    }