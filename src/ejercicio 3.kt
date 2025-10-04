fun main (args: Array<String>) {

    do {
        println("ingrese un numero")
        val numero: Int = readLine()!!.toInt()

        for(i in 1..numero){
            if (i % 2 == 0) {
                println("el numero $i es par")
            }
        }

        println("desea seguir probando? (si/no)")
        val otro: String = readLine()!!

    }while(otro == "si");
}