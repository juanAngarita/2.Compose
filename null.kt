
fun main(){

    var cadenaTexto = "hola"
    println(cadenaTexto)
    //cadenaTexto = null
    //println(cadenaTexto)

    //nullable
    var cadenaTexto2: String? = "hola"
    println(cadenaTexto)
    cadenaTexto2 = null
    println(cadenaTexto2)

    //null.metodo o null.propiedad

    // 1. safe call operator ?.
    val nombrePersona: String? = "a"
    println(nombrePersona?.length)

    //2. not null assetion !! (mala practica, pero...)
    println(nombrePersona!!.length)

    // 3. if else
    if(nombrePersona != null){
        println(nombrePersona.length)
    }
    //expresiones nullables
    var largoNombre = if(nombrePersona != null){
        nombrePersona.length
    } else {
        0
    }

    // 4. elvis operator
    val valorInternet: String? = null
    val valorPantalla = valorInternet?.length ?: -1
    println(valorPantalla)

}