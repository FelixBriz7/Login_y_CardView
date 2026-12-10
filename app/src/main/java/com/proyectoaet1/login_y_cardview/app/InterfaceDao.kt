package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
Esta interfaz es el "contrato" de acceso a datos. Dice QUE se puede pedir
(la lista de videojuegos), pero no COMO se consigue. Asi, si mañana cambiamos
el Repository por una base de datos, el resto de la app ni se entera.
 */
interface InterfaceDao {
    fun getVideojuegos(): List<Videojuego>
}
