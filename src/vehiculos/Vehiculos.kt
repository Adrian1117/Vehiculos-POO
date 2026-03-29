package vehiculos

// 🔹 Clase base
open class Vehiculo(
    open var marca: String,
    open var velocidad: Int
) {

    open val tipo = "Vehículo"

    open fun mostrarInfo() {
        println("Tipo: $tipo")
        println("Marca: $marca")
        println("Velocidad: $velocidad km/h")
        println("-----------")
    }
}

// 🔹 Subclase
class Auto(
    marca: String,
    velocidad: Int,
    var puertas: Int
) : Vehiculo(marca, velocidad) {

    override val tipo = "Auto"

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Puertas: $puertas")
        println("-----------")
    }
}

// 🔹 Clase abstracta
abstract class Transporte {
    abstract val combustible: String
}

// 🔹 Interfaz
interface AccionVehiculo {
    fun acelerar()
}

// 🔹 Clase Moto
class Moto(
    marca: String,
    velocidad: Int
) : Vehiculo(marca, velocidad), AccionVehiculo {

    override val tipo = "Moto"

    override fun acelerar() {
        println("La moto acelera rápidamente")
    }
}

// 🔹 Clase Camión
class Camion(
    marca: String,
    velocidad: Int
) : Vehiculo(marca, velocidad), AccionVehiculo {

    override val tipo = "Camión"

    override fun acelerar() {
        println("El camión acelera lentamente")
    }
}

// 🔹 Función principal del sistema
fun ejecutarSistema() {

    println("=== AUTO ===")
    val auto = Auto("Toyota", 180, 4)
    auto.mostrarInfo()

    println("=== MOTO ===")
    val moto = Moto("Yamaha", 120)
    moto.mostrarInfo()
    moto.acelerar()

    println("=== CAMIÓN ===")
    val camion = Camion("Volvo", 90)
    camion.mostrarInfo()
    camion.acelerar()
}