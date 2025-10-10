package com.pjsoft.fakestoreapp.solid

// A PIE (ABSTRACCION, POLIMORFISMO, HERENCIA y Encapsulamiento)

// 1. S -> Principio de responsabilidad unica (Single Responsability Principle)
// Cada clase solo debe de tener una responsabilidad

// Violacion de principio

class Reportes{
    fun generarReporrte(){}
    fun guardarReporte(){}
    fun enviarReporte(){}
    fun generarReporte(){}
    fun guardarEnLaNube(){}
}

// Arreglo del problema
class GeneradorReportes{
    fun generarReporte(){}
    fun generarReportePDF(){}

    private fun transformFromPDDFtoCSV(){}
}

class EnviarReporte{
    fun enviarReportePorCorreo(){}
    fun enviarReportePorTelefono(){}
}

class AlmacenadorReportes(){
    fun guardarEnNube(){}
    fun guardarEnComputadora(){}
}