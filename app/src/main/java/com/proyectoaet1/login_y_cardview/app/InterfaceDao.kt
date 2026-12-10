package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
Esta interfaz es el "contrato" de acceso a datos. Dice QUE se puede hacer con los
videojuegos (las 4 operaciones del CRUD), pero no COMO se hace. Asi, si mañana cambiamos
el Repository por una base de datos, el resto de la app ni se entera.
 */
interface InterfaceDao {
    fun getVideojuegos(): MutableList<Videojuego>;                     //Leer (R)
    fun addVideojuego(videojuego: Videojuego);                          //Crear (C)
    fun updateVideojuego(posicion: Int, videojuego: Videojuego);        //Actualizar (U)
    fun deleteVideojuego(posicion: Int);                                //Borrar (D)
}
