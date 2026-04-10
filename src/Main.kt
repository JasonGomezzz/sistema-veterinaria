// ============================================================
//  SISTEMA DE VETERINARIA - PetCare  (Seccion D)
//  Conceptos: Clase Abstracta, Interfaz, Herencia, Polimorfismo
// ============================================================

// ------------------------------------------------------------------
// INTERFAZ: Tratable
// Contrato que obliga a TODA mascota a saber diagnosticarse
// y calcular el costo de su consulta.
// ------------------------------------------------------------------
interface Tratable {
    fun diagnosticar(): String
    fun calcularCostoConsulta(): Double
    fun mostrarFicha()
}

// ------------------------------------------------------------------
// CLASE ABSTRACTA: Mascota
// No se puede instanciar directamente.
// Define atributos comunes y obliga a las subclases a implementar
// emitirSonido() con la palabra clave abstract.
// ------------------------------------------------------------------
abstract class Mascota(
    private val _nombre: String,
    private val _edad: Int,
    private val _peso: Double
) : Tratable {

    fun getNombre() = _nombre
    fun getEdad()   = _edad
    fun getPeso()   = _peso

    // Metodo abstracto: cada subclase define su propio sonido
    abstract fun emitirSonido(): String

    override fun mostrarFicha() {
        println("==============================")
        println("  FICHA DE MASCOTA")
        println("==============================")
        println("  Nombre      : $_nombre")
        println("  Edad        : $_edad anios")
        println("  Peso        : $_peso kg")
        println("  Sonido      : ${emitirSonido()}")
        println("  Diagnostico : ${diagnosticar()}")
        println("  Costo       : S/. ${calcularCostoConsulta()}")
        println("==============================")
    }
}

// ------------------------------------------------------------------
// SUBCLASE: Perro
// Hereda de Mascota. Agrega atributo especifico: raza.
// Costo consulta: 80.0 + peso * 2.5
// ------------------------------------------------------------------
class Perro(
    nombre: String,
    edad: Int,
    peso: Double,
    private val _raza: String
) : Mascota(nombre, edad, peso) {

    fun getRaza() = _raza

    override fun calcularCostoConsulta(): Double = 80.0 + getPeso() * 2.5

    override fun diagnosticar(): String =
        "Revision general canina para raza $_raza. Estado: saludable."

    override fun emitirSonido(): String = "Guau"

    override fun mostrarFicha() {
        println("==============================")
        println("  FICHA - PERRO")
        println("==============================")
        println("  Nombre      : ${getNombre()}")
        println("  Raza        : $_raza")
        println("  Edad        : ${getEdad()} anios")
        println("  Peso        : ${getPeso()} kg")
        println("  Sonido      : ${emitirSonido()}")
        println("  Diagnostico : ${diagnosticar()}")
        println("  Costo       : S/. ${calcularCostoConsulta()}")
        println("==============================")
    }
}

// ------------------------------------------------------------------
// SUBCLASE: Gato
// Hereda de Mascota. Agrega atributo especifico: esIndoor.
// Costo consulta: 65.0 + peso * 2.0
// ------------------------------------------------------------------
class Gato(
    nombre: String,
    edad: Int,
    peso: Double,
    private val _esIndoor: Boolean
) : Mascota(nombre, edad, peso) {

    fun esIndoor() = _esIndoor

    override fun calcularCostoConsulta(): Double = 65.0 + getPeso() * 2.0

    override fun diagnosticar(): String {
        val ambiente = if (_esIndoor) "interior" else "exterior"
        return "Revision general felina (gato de $ambiente). Estado: optimo."
    }

    override fun emitirSonido(): String = "Miau"

    override fun mostrarFicha() {
        println("==============================")
        println("  FICHA - GATO")
        println("==============================")
        println("  Nombre      : ${getNombre()}")
        println("  Tipo        : ${if (_esIndoor) "Indoor (interior)" else "Outdoor (exterior)"}")
        println("  Edad        : ${getEdad()} anios")
        println("  Peso        : ${getPeso()} kg")
        println("  Sonido      : ${emitirSonido()}")
        println("  Diagnostico : ${diagnosticar()}")
        println("  Costo       : S/. ${calcularCostoConsulta()}")
        println("==============================")
    }
}

// ------------------------------------------------------------------
// CLASE: Duenio
// COMPOSICION: un Duenio "tiene" una lista de Mascotas.
// El polimorfismo ocurre en listarMascotas(): se llama mostrarFicha()
// sin importar si el objeto es Perro o Gato.
// ------------------------------------------------------------------
class Duenio(
    private val _nombre: String,
    private val _telefono: String
) {
    private val _mascotas: MutableList<Mascota> = mutableListOf()

    fun getNombre() = _nombre

    fun registrarMascota(mascota: Mascota) {
        _mascotas.add(mascota)
        println("Mascota '${mascota.getNombre()}' registrada para el duenio $_nombre.")
    }

    // POLIMORFISMO: recorre la lista y llama mostrarFicha()
    // Kotlin decide en tiempo de ejecucion si es Perro o Gato
    fun listarMascotas() {
        println("\nMASCOTAS DE: $_nombre  (Tel: $_telefono)")
        println("  Total registradas: ${_mascotas.size}")
        if (_mascotas.isEmpty()) {
            println("  (Sin mascotas registradas)")
        } else {
            for (mascota in _mascotas) {
                mascota.mostrarFicha()
            }
        }
    }
}

// ------------------------------------------------------------------
// FUNCION MAIN: prueba toda la logica del sistema
// ------------------------------------------------------------------
fun main() {
    println("=================================")
    println("  CLINICA VETERINARIA PETCARE    ")
    println("=================================\n")

    // Crear mascotas
    val perro1 = Perro(nombre = "Max",   edad = 3, peso = 12.5, _raza = "Labrador")
    val perro2 = Perro(nombre = "Rocky", edad = 5, peso = 8.0,  _raza = "Bulldog")
    val gato1  = Gato(nombre  = "Luna",  edad = 2, peso = 4.2,  _esIndoor = true)
    val gato2  = Gato(nombre  = "Simba", edad = 4, peso = 5.0,  _esIndoor = false)

    // Crear duenios
    val duenio1 = Duenio(_nombre = "Carlos Perez", _telefono = "987654321")
    val duenio2 = Duenio(_nombre = "Maria Garcia", _telefono = "912345678")

    // Registrar mascotas
    println("--- REGISTRANDO MASCOTAS ---")
    duenio1.registrarMascota(perro1)
    duenio1.registrarMascota(gato1)
    duenio2.registrarMascota(perro2)
    duenio2.registrarMascota(gato2)

    // Listar fichas completas (aqui ocurre el polimorfismo)
    println("\n--- FICHAS COMPLETAS ---")
    duenio1.listarMascotas()
    duenio2.listarMascotas()

    // Demo lista polimorfica
    println("\n--- DEMO LISTA POLIMORFICA: List<Mascota> ---")
    val todasLasMascotas: List<Mascota> = listOf(perro1, gato1, perro2, gato2)
    for (m in todasLasMascotas) {
        println("${m.getNombre()} dice: ${m.emitirSonido()} | Costo: S/. ${m.calcularCostoConsulta()}")
    }
}