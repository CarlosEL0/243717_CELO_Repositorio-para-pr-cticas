fun main (args: Array<String>){
    println("vamos a hacer pocion multijugos, ingresa la cantidad de ml")
    var cantidad=readLine()!!.toDouble();

    if(cantidad>100){
        println("es una excelente pocion multijugos")
    }
    else{
        println("La poción es mediocre, sangre sucia inmunda")
    }
}