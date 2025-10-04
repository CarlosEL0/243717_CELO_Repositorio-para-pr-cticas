package electrodomesticos

open class Electrodomestico {

    companion object {
        const val PRECIO_BASE = 100.0
        const val CONSUMO_ENERGETICO = 'F'
        const val PESO = 5.0
        const val COLOR = "blanco"
    }

    protected var precioBase: Double
    protected var consumoEnergetico: Char
    protected var peso: Double
    protected var color: String

    constructor() {
        this.precioBase = PRECIO_BASE
        this.consumoEnergetico = CONSUMO_ENERGETICO
        this.peso = PESO
        this.color = COLOR
    }

    constructor(precioBase: Double, peso: Double) {
        this.precioBase = precioBase
        this.consumoEnergetico = CONSUMO_ENERGETICO
        this.peso = peso
        this.color = COLOR
    }

    constructor(precioBase: Double, peso: Double, consumoEnergetico: Char, color: String) {
        this.precioBase = precioBase
        this.peso = peso
        this.consumoEnergetico = comprobarConsumoEnergetico(consumoEnergetico)
        this.color = comprobarColor(color)
    }

    // Métodos get
    fun getPrecioBase(): Double = precioBase
    fun getConsumoEnergetico(): Char = consumoEnergetico
    fun getPeso(): Double = peso
    fun getColor(): String = color

    // Métodos privados de comprobación
    private fun comprobarConsumoEnergetico(letra: Char): Char {
        val letraUpper = letra.uppercaseChar()
        return if (letraUpper in 'A'..'F') letraUpper else CONSUMO_ENERGETICO
    }

    private fun comprobarColor(color: String): String {
        val coloresDisponibles = arrayOf("blanco", "negro", "rojo", "azul", "gris")
        val colorNormalizado = color.lowercase()
        return if (colorNormalizado in coloresDisponibles) colorNormalizado else COLOR
    }

    // Cálculo del precio final base
    open fun precioFinal(): Double {
        var precioFinal = this.precioBase

        // Suma por consumo
        precioFinal += when (this.consumoEnergetico) {
            'A' -> 100.0
            'B' -> 80.0
            'C' -> 60.0
            'D' -> 50.0
            'E' -> 30.0
            'F' -> 10.0
            else -> {
                println("El consumo energético no es válido")
                0.0
            }
        }

        // Suma por peso
        precioFinal += when {
            peso in 0.0..19.0 -> 10.0
            peso in 20.0..49.0 -> 50.0
            peso in 50.0..79.0 -> 80.0
            peso >= 80.0 -> 100.0
            else -> 0.0
        }

        return precioFinal
    }
}