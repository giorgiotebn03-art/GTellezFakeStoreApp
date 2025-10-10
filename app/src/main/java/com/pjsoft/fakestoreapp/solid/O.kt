package com.pjsoft.fakestoreapp.solid

// 2. Principio de Abierto/Cerrado -> Open/Close Principle
// El codigo debe de esstar abierto para extender la funcionalidad pero cerrado para modificar

// Violacion del principio
class CalculadoraDescuentos{
    fun clacularDescuento(precio: Double, tipo: String) : Double {
        val result = if(tipo == "Estudiante") precio * 0.9
        else if(tipo == "PREFESOR") precio * 0.95 else precio
        return result
    }
}


// Solucion al principio

interface Discount {
    fun apply(price:Double) : Double
}

class StudentDiscount : Discount{
    override fun apply(price: Double): Double {
        return  price * 0.9
    }
}

class TeacherDiscount : Discount{
    override fun apply(price: Double): Double {
        return price * 0.95
    }
}