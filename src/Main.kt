fun main (args: Array<String>){

    var number: Int = 0;
    var plus: Int = 0;
    var factorial: Int = number;

    println("ingresa la cantidad dfactorial = numbere numeros a repetir");
    number = readLine()!!.toInt();
    factorial = number;

    for (i in 1..number){
        plus += i;
    }

    while(number > 0){
        number -= 1;
        factorial *= number;
        if(number == 1){
            break;
        }
    }

    println("""la sumatoria es: $plus
        |y el factorial de es: $factorial""".trimMargin());



    }
