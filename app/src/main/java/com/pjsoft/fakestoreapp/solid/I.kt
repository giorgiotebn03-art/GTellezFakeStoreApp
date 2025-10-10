package com.pjsoft.fakestoreapp.solid

// 3. Principio de Segregaccion de Interfaz (Interface Segregation Principle)

// Las interfaces deben de ser especificas, y no obligar a implementar metodos innecesarios


// Violaciond el principio
interface Trabajador{
    fun trabajan()
    fun descansar()
    fun comer()
    fun cobrar()
}

class Persona : Trabajador{
    override fun trabajan() {
        TODO("Not yet implemented")
    }

    override fun descansar() {
        TODO("Not yet implemented")
    }

    override fun comer() {
        TODO("Not yet implemented")
    }

    override fun cobrar() {
        TODO("Not yet implemented")
    }
}

class Robot : Trabajador{
    override fun trabajan() {
        TODO("Not yet implemented")
    }

    override fun descansar() {
        TODO("Not yet implemented")
    }

    override fun comer() {
        TODO("Not yet implemented")
    }

    override fun cobrar() {
        TODO("Not yet implemented")
    }
}

// Solucion
interface Worker{
    fun work()
    fun rest()
}

interface Eatable{
    fun eat()
}

interface Cashier{
    fun cash()
}

class Person : Worker,Eatable, Cashier{
    override fun cash() {
        TODO("Not yet implemented")
    }

    override fun rest() {
        TODO("Not yet implemented")
    }

    override fun eat() {
        TODO("Not yet implemented")
    }

    override fun work() {
        TODO("Not yet implemented")
    }
}

class RobotImpl : Worker{
    override fun rest() {
        TODO("Not yet implemented")
    }

    override fun work() {
        TODO("Not yet implemented")
    }
}
