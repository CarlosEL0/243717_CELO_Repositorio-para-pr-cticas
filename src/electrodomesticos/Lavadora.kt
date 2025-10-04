package electrodomesticos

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