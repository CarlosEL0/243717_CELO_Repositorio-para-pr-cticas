package electrodomesticos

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