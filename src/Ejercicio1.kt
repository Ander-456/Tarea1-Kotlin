fun main() {
    val peso = 70.0
    val altura = 1.75

    val imc = peso / (altura * altura)

    val categoria = when {
        imc < 18.5 -> "Bajo peso"
        imc < 25.0 -> "Normal"
        imc < 30.0 -> "Sobrepeso"
        else -> "Obesidad"
    }

    println("IMC: ${String.format("%.2f", imc)}")
    println("Categoria: $categoria")
}