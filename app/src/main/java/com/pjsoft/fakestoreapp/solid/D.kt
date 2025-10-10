package com.pjsoft.fakestoreapp.solid

// 4. Principio de Inversion de Dependencias (Dependency Inversion Principle)
// Las clases deben depender de ABSTRACCIONES en lugar de CONSTRUCCIONES


// Violacion del principio

class MySqlDatabase{
    fun save(data:String){
        val connectionString = ""
        print("Salvando datos")
    }
}

class MongoDatabase{
    val database = MongoDatabase()
    fun save(data :String){
        val connectionString = ""
        println("Datos Salvados")
    }
}

class AdminDB{
    val database = MySqlDatabase()
    fun save(data:Double){
        val sanitizarDatos = data.toString()
        database.save(sanitizarDatos)
    }
}


//Solucion
interface Database{
    fun save(data : String)

}

class MySQLDatabaseImpl : Database{
    override fun save(data: String) {
        TODO("Not yet implemented")
    }
}

class MongoDatabaseImpl : Database{
    override fun save(data: String) {
        TODO("Not yet implemented")
    }
}

// Patron de diseño repository
// INYECCION DE DEPENDENCIAS
class UserRepositoty(val database: Database){
    fun save(data: String){
        database.save(data)
    }
}

fun main(){
    val userRepositoty = UserRepositoty(MySQLDatabaseImpl())
}

