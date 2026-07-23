
fun main(){

    // escribir en consola
    println("Hola mundo")

    //var, val
    val numero = 10
    var edad = 20
    edad = 30

    val nombre = "Diego"

    //String, Int, Float, Double, Boolean
    var numero2: Int = 10

    println("Mi edad es: " + edad + " anios")
    println("Mi edad es $edad anios")

    val contactosViejos = 3
    val contactosNuevos = 4

    println("Tengo en total ${contactosNuevos + contactosViejos} contactos")

    var number = 3
    if(number > 0){
        println("El numero es positivo")
    } else if (number < 0){
        println("El numero es negativo")
    } else {
        println("El numero es 0")
    }

    val opcion = 'a'
    when(opcion){
        'a' -> {
            println("Opcion a")
            println("Opcion ha sido presionada")
        }
        'b' -> println("Opcion b")
        'c' -> println("Opcion c")
        else -> println("Opcion no valida")
    }

    val caracter = 3
    when(caracter){
        0,1 -> println("Caracter 0 o 1")
        in 2..5 -> println("Caracter entre 2 y 5")
        else -> println("Caracter no valido")
    }

    when {
        number > 0 -> println("El numero es positivo")
        number < 0 -> println("El numero es negativo")
        else -> println("El numero es 0")
    }

    for(i in 1..10 step 2){
        println("Iteracion $i")
    }

    val nombres = listOf("Diego", "Luis", "Ricardo")
    for (nombre in nombres){
        println("Nombre: $nombre")
    }

    nombres.forEach{
        println("Nombre: $it")
    }

    //expresiones
    var esPositivo = false;
    if(number > 0){
        println("El numero es positivo")
        esPositivo = true
    } else esPositivo = false

    var esPositivo2 =  if(number > 0) {
        println("El numero es positivo")
        println("El numero es positivo")
        true
    } else false

    number = 99
    var tipo = when(number){
        in 1..100 -> "Numero entre 1 y 100"
        in 101..200 -> "Numero entre 101 y 200"
        else -> "Numero fuera de rango"
    }

    var variable: Any = 12

    tipo = when(variable){
        is Int -> "Es un entero"
        is String -> "Es una cadena"
        else -> "No se sabe"
    }


}