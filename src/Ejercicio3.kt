data class Estudiante(val nombre: String, val grado: Int, val notas: List<Double>) {
    val promedio: Double
        get() = notas.average()
}

fun main() {
    val estudiantes = listOf(
        Estudiante("Nills", 3, listOf(80.0, 75.0, 90.0)),
        Estudiante("Jose", 3, listOf(60.0, 65.0, 70.0)),
        Estudiante("Rigo", 3, listOf(95.0, 92.0, 88.0)),
        Estudiante("Karla", 3, listOf(70.0, 72.0, 68.0)),
        Estudiante("Kristel", 3, listOf(85.0, 87.0, 90.0))
    )

    val resultado = estudiantes
        .filter { it.promedio >= 70.0 }
        .sortedByDescending { it.promedio }

    resultado.take(3).forEach {
        println("${it.nombre} - ${String.format("%.1f", it.promedio)}")
    }
}