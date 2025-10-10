package com.pjsoft.fakestoreapp.designPatterns

// Inyeccion de Dependencias
// Separar la creacion de dependencias y el uso de las mismas
// Mejorar la modularidad

abstract class Storage{

}

class HDD: Storage(){

}

class SSD: Storage(){

}

class MB{

}

class Ram{

}

class Computer(val ram : Ram, val storage: Storage, mb : MB){

}

fun main(){
    val computer = Computer(
        ram = Ram(),
        storage = HDD(),//SSD()
        mb = MB()
    )
}