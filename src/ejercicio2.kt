fun celsiusAFahrenheit(c: Double) = (c * 9/5) + 32

fun fahrenheitACelsius(f: Double) = (f - 32) * 5/9

fun celsiusAKelvin(c: Double) = c + 273.15

fun convertir(valor: Double, desde: String, hasta: String): Double {
    return when {
        desde == "C" && hasta == "F" -> celsiusAFahrenheit(valor)
        desde == "F" && hasta == "C" -> fahrenheitACelsius(valor)
        desde == "C" && hasta == "K" -> celsiusAKelvin(valor)
        else -> valor
    }
}

fun main() {
    println("100C a F: ${convertir(100.0, "C", "F")}")
    println("0C a K: ${convertir(0.0, "C", "K")}")
    println("32F a C: ${convertir(32.0, "F", "C")}")
}