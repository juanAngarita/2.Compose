
fun main(){
    var perro = Perro(
        "Firulais",
        10,
        "Chihuahua",
        Sexo.HEMBRA
    )

    println(perro)

    Guarderia.agregarPerro(
        perro
    )

    println(Guarderia.mostrarPerros())
}