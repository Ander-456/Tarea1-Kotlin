data class Producto(val id: Int, val nombre: String, val precio: Double, var stock: Int)

sealed class OpInventario {
    data class Exito(val datos: Any): OpInventario()
    data class Error(val mensaje: String): OpInventario()
    object SinStock: OpInventario()
}

val inventario = mutableListOf<Producto>()

fun agregarProducto(p: Producto): OpInventario {
    inventario.add(p)
    return OpInventario.Exito(p)
}

fun buscarPorId(id: Int): Producto? = inventario.find { it.id == id }

fun actualizarStock(id: Int, cantidad: Int): OpInventario {
    val producto = buscarPorId(id) ?: return OpInventario.Error("No existe")

    return if (producto.stock + cantidad < 0) {
        OpInventario.SinStock
    } else {
        producto.stock += cantidad
        OpInventario.Exito(producto)
    }
}

fun listarDisponibles(): List<Producto> = inventario.filter { it.stock > 0 }

fun List<Producto>.valorTotal(): Double = this.sumOf { it.precio * it.stock }

fun List<Producto>.buscarPorNombre(query: String): List<Producto> =
    this.filter { it.nombre.contains(query, ignoreCase = true) }

fun main() {

    agregarProducto(Producto(1, "Laptop", 800.0, 5))
    agregarProducto(Producto(2, "Mouse", 20.0, 10))
    agregarProducto(Producto(3, "Teclado", 50.0, 8))
    agregarProducto(Producto(4, "Monitor", 200.0, 3))
    agregarProducto(Producto(5, "USB", 10.0, 0))

    println(buscarPorId(1))

    println(actualizarStock(1, -2))

    println(listarDisponibles())

    println("Valor total: ${inventario.valorTotal()}")

    println(inventario.buscarPorNombre("mo"))
}