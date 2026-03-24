data class Contacto(val nombre: String, val telefono: String?, val email: String?)

fun main() {

    val agenda: Map<String, Contacto?> = mapOf(
        "1" to Contacto("Rigo", "12345678", null),
        "2" to Contacto("Jose", null, "jose@email.com"),
        "3" to Contacto("Nills", "87654321", "Nills@email.com"),
        "4" to null
    )

    fun buscarContacto(id: String): Contacto? = agenda[id]

    val contacto = buscarContacto("2")

    contacto?.let {
        val telefono = it.telefono ?: "No disponible"
        val email = it.email ?: "No disponible"

        println("Nombre: ${it.nombre}")
        println("Telefono: $telefono")
        println("Email: $email")
    } ?: println("Contacto no existe")
}