package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
Repository es nuestro "almacen" de datos en memoria. Es un object, o sea, solo
existe uno en toda la app (como el unico almacen de una tienda).
De momento los datos estan escritos a mano; mas adelante vendran de una base de datos.
 */
object Repository {

    val listaVideojuegos: List<Videojuego> = listOf(
        Videojuego("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "Aventura", 2023),
        Videojuego("God of War Ragnarök", "PS5", "Accion", 2022),
        Videojuego("Minecraft", "PC", "Sandbox", 2011),
        Videojuego("EA Sports FC 25", "PS5", "Deportes", 2024),
        Videojuego("Halo Infinite", "Xbox Series X", "Shooter", 2021),
        Videojuego("Mario Kart 8 Deluxe", "Nintendo Switch", "Carreras", 2017),
        Videojuego("Elden Ring", "PC", "Rol", 2022),
        Videojuego("Forza Horizon 5", "Xbox Series X", "Carreras", 2021)
    );
}
