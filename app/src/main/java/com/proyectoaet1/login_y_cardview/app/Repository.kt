package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Plataforma
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
Repository es nuestro "almacen" de datos en memoria. Es un object, o sea, solo
existe uno en toda la app (como el unico almacen de una tienda).

En la version 1.2 la lista de videojuegos es MUTABLE: el CRUD (alta, edicion y borrado)
se hace directamente aqui a traves del DAO. Asi, aunque el fragmento se destruya y se
vuelva a crear (por ejemplo al navegar), los cambios siguen guardados mientras la app este abierta.
 */
object Repository {

    val listaVideojuegos: MutableList<Videojuego> = mutableListOf(
        Videojuego("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "Aventura", 2023),
        Videojuego("God of War Ragnarök", "PS5", "Accion", 2022),
        Videojuego("Minecraft", "PC", "Sandbox", 2011),
        Videojuego("EA Sports FC 25", "PS5", "Deportes", 2024),
        Videojuego("Halo Infinite", "Xbox Series X", "Shooter", 2021),
        Videojuego("Mario Kart 8 Deluxe", "Nintendo Switch", "Carreras", 2017),
        Videojuego("Elden Ring", "PC", "Rol", 2022),
        Videojuego("Forza Horizon 5", "Xbox Series X", "Carreras", 2021)
    );

    //Lista del listado horizontal. Esta no tiene CRUD, asi que puede ser inmutable
    val listaPlataformas: List<Plataforma> = listOf(
        Plataforma("PS5", "Sony"),
        Plataforma("Xbox Series X", "Microsoft"),
        Plataforma("Nintendo Switch", "Nintendo"),
        Plataforma("PC", "Varios"),
        Plataforma("Steam Deck", "Valve"),
        Plataforma("Movil", "Android / iOS")
    );
}
