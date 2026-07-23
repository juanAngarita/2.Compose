open class Persona(var nombre: String, edad: Int){

    var altura: Int = 170

    constructor(nombre: String, edad: Int, altura: Int): this(nombre, edad){
        this.altura = altura
    }
    //value nuevo
    //field valor del campo
    var edad: Int = edad
        set(value){
            if(value > 0){
                field = value
            } else {
                field = 0
            }
        }

    open fun saludar(){
        println("Hola")
        println("Mi nombre es $nombre y tengo $edad anios")
    }
}

class Trabajador(nombre: String, edad: Int, val salario: Double, val trabajo: String): Persona(nombre, edad){
    var ahorro = 0.0

    override fun saludar() {
        super.saludar()
        println("Mi trabajo es $trabajo")
        println("Mi salario es $salario")
    }

    fun trabajar(){
        ahorro += salario
    }
}

fun main(){
    val persona = Persona("Juan",27)

    println(persona.edad)
    println(persona.altura)

    persona.edad = 100

    println(persona.edad)
    persona.edad = -1

    println(persona.edad)

    persona.saludar()

    val persona2 = Persona("Diego", 30, 180)

    println(persona2.edad)
    println(persona2.altura)

    val t1 = Trabajador("Diego", 30, 1000.0, "Programador")

    t1.saludar()
    t1.trabajar()
    println(t1.ahorro)
}