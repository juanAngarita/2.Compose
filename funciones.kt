import java.lang.Math.pow
import kotlin.math.pow


class Estudiante(var edad: Int, var promedio: Double){

}

fun main(){

    saludo()
    println(sumarCinco(10))

    mostrarNumero10()
    val mostrarNumeroFunction = ::mostrarNumero10
    mostrarNumeroFunction()

    realizar5veces(::mostrarNumero10)
    realizar5veces(mostrarNumero20)

    mostrarNumero10()
    mostrarNumero20()

    mostrarNumero(100)
    mostrarNumeroArrow(100)

    mostrarInformacion("Juan",27)
    println(sumar(10,20))

    mostrarDecimal(20.0)

    operacionMatematica(10,2, ::sumar)

    operacionMatematica(20,3, multiplicar)

    operacionMatematica(20,3, { a, b -> a - b })

    operacionMatematica(20,3) { a, b -> a - b }

    // fun poo
    // arrow callbacks

    //callback

   presionarBoton(::mostrarMensaje)

    presionarBoton(mostrarMensajeArrow)

    presionarBoton({ println("Mensaje") })

    presionarBoton {
        println("Mensaje")
    }

    //Lista de estudiante

    val estudiantes = mutableListOf<Estudiante>()
    estudiantes.add(Estudiante(10,4.0))
    estudiantes.add(Estudiante(20,3.0))
    estudiantes.add(Estudiante(15,2.0))

    estudiantes.forEach(action = { estudiante ->
        println(estudiante.edad)
    })

    estudiantes.forEach{ estudiante ->
        println(estudiante.edad)
    }

    estudiantes.forEach{
        println(it.edad)
    }

    val estudianteMayorPromedio = estudiantes.maxBy { estudiante -> estudiante.promedio }

    println(estudianteMayorPromedio?.promedio)

    println(exponer(4.0))

    println(exponer(4.0, 3.0))

    println(exponer(exponente = 4.0, base = 3.0))
}

fun exponer( base: Double, exponente: Double = 2.0): Double {
    return base.pow(exponente)
}

val mostrarMensajeArrow: () -> Unit = {
    println("Mensaje")
}

fun mostrarMensaje() {
    println("Mensaje")
}

fun presionarBoton( callback: () -> Unit) {
    println("click")
    callback()
}

val multiplicar: (Int, Int) -> Int = {
    a, b -> a * b
}

fun sumar(a: Int, b: Int): Int {
    return a + b
}

fun operacionMatematica(a: Int, b: Int, function: (Int, Int) -> Int): Int {
    return function(a,b)
}

val mostrarInformacion: (String, Int) -> Unit = { nombre, edad ->
    println("Mi nombre es $nombre y tengo $edad anios")
}

val sumar: (Int, Int) -> Int = { a, b ->
    println("Sumando $a y $b")
    a+b
}

val mostrarDecimal: (Double) -> Unit = {
    println("El numero es $it")
}

//void Unit
fun saludo(): Unit{
    println("Saludo")
}
fun sumarCinco(numero: Int): Int {
    return numero + 5
}

fun mostrarNumero10(): Unit{
    println("El numero es 10")
}

val mostrarNumero20: () -> Unit = {
    println("El numero es 20")
}

fun mostrarNumero(numero: Int): Unit{
    println("El numero es $numero")
}

val mostrarNumeroArrow: (Int) -> Unit = { numero ->
    println("El numero es $numero")
}

//Parametros son variables
//funcion diferente variable que  guarda una funcion
fun realizar5veces(function: () -> Unit){
    for(i in 1..5){
        function()
    }
}


