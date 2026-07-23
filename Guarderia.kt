//objeto
//singleton
//unico
//acceder desde cualquier parte
object Guarderia {

    val listaPerros = mutableListOf<Perro>(
        Perro("Firulais", 10, "Chihuahua", Sexo.HEMBRA),
        Perro("Firulais", 10, "Chihuahua", Sexo.HEMBRA),
        Perro("Firulais", 10, "Chihuahua", Sexo.HEMBRA),
        Perro("Firulais", 10, "Chihuahua", Sexo.HEMBRA),
    )

    fun agregarPerro(perro: Perro) = listaPerros.add(perro)

    fun eliminarPerro(perro: Perro) = listaPerros.remove(perro)

    fun buscarPerro(perro: Perro) = listaPerros.find { it == perro }

    fun mostrarPerros() = listaPerros

}