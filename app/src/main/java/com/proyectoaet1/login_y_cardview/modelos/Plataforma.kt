package com.proyectoaet1.login_y_cardview.modelos

/*
Segunda clase POJO, para el listado horizontal de arriba.
Es la "ficha" de una consola o plataforma donde se juega.
 */
class Plataforma(
    var nombre: String,      //Nombre de la plataforma: PS5, Switch...
    var fabricante: String   //Quien la fabrica: Sony, Nintendo...
) {

    override fun toString(): String {
        return "Plataforma(nombre='$nombre', fabricante='$fabricante')";
    }
}
