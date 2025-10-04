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

class Lavadora : Electrodomestico {
    
    companion object {
        const val CARGA = 5.0
    }
    
    private var carga: Double
    
    constructor() : super() {
        this.carga = CARGA
    }
    
    constructor(precioBase: Double, peso: Double) : super(precioBase, peso) {
        this.carga = CARGA
    }
    
    constructor(precioBase: Double, peso: Double, consumo: Char, color: String, carga: Double) 
            : super(precioBase, peso, consumo, color) {
        this.carga = carga
    }
    
    fun getCarga(): Double = carga
    
    override fun precioFinal(): Double {
        var precioPadre = super.precioFinal()
        
        if (this.carga > 30) {
            precioPadre += 50
        }
        
        return precioPadre
    }
}

class Television : Electrodomestico {
    
    companion object {
        const val RESOLUCION = 20
        const val SINTONIZADOR_TDT = false
    }
    
    private var resolucion: Int
    private var sintonizadorTDT: Boolean
    
    constructor() : super() {
        this.resolucion = RESOLUCION
        this.sintonizadorTDT = SINTONIZADOR_TDT
    }
    
    constructor(precioBase: Double, peso: Double) : super(precioBase, peso) {
        this.resolucion = RESOLUCION
        this.sintonizadorTDT = SINTONIZADOR_TDT
    }
    
    constructor(precioBase: Double, peso: Double, consumo: Char, color: String, 
                resolucion: Int, sintonizadorTDT: Boolean) 
            : super(precioBase, peso, consumo, color) {
        this.resolucion = resolucion
        this.sintonizadorTDT = sintonizadorTDT
    }
    
    fun getResolucion(): Int = resolucion
    fun isSintonizadorTDT(): Boolean = sintonizadorTDT
    
    override fun precioFinal(): Double {
        var precioPadre = super.precioFinal()
        
        if (this.resolucion > 40) {
            precioPadre *= 1.30 // Aumento del 30%
        }
        if (this.sintonizadorTDT) {
            precioPadre += 50
        }
        
        return precioPadre
    }
}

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
