package com.proyectoaet1.login_y_cardview.modelos

/*
Nuestra clase POJO. Es como la "ficha" de un videojuego: solo guarda sus datos,
no hace nada mas. Cada CardView del listado va a pintar una de estas fichas.
 */
class Videojuego(
    var nombre: String,      //Nombre del juego, por ejemplo "Minecraft"
    var plataforma: String,  //Donde se juega: PC, PS5, Switch...
    var genero: String,      //Tipo de juego: aventura, deportes, shooter...
    var anio: Int            //Año en el que salio
) {

    //Con toString podemos sacar el juego por consola de forma legible (nos sirve para depurar)
    override fun toString(): String {
        return "Videojuego(nombre='$nombre', plataforma='$plataforma', genero='$genero', anio=$anio)";
    }
}
