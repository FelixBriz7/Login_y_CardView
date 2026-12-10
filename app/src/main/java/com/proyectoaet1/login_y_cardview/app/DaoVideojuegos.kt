package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El DAO es el "dependiente" que va al almacen (Repository) a por los datos, o a dejarlos.
Tiene el constructor privado para que nadie pueda crear otro: solo existe myDao.

"by lazy" significa que el objeto no se crea hasta la primera vez que alguien lo usa,
y a partir de ahi siempre se reutiliza el mismo (patron singleton, como en el ejemplo del profesor).
 */
class DaoVideojuegos private constructor() : InterfaceDao {

    companion object {
        val myDao: DaoVideojuegos by lazy {
            DaoVideojuegos();  //Solo se crea una vez
        }
    }

    //Devuelve la lista del Repository (la misma, no una copia, para que los cambios se vean en todos lados)
    override fun getVideojuegos(): MutableList<Videojuego> = Repository.listaVideojuegos;

    //Añade el juego al final de la lista
    override fun addVideojuego(videojuego: Videojuego) {
        Repository.listaVideojuegos.add(videojuego);
    }

    //Sustituye el juego de esa posicion por el editado
    override fun updateVideojuego(posicion: Int, videojuego: Videojuego) {
        Repository.listaVideojuegos[posicion] = videojuego;
    }

    //Quita el juego de esa posicion
    override fun deleteVideojuego(posicion: Int) {
        Repository.listaVideojuegos.removeAt(posicion);
    }
}
