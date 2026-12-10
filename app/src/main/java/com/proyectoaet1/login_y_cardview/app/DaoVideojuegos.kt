package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El DAO es el "dependiente" que va al almacen (Repository) a por los datos.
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

    //Simula que vamos a la base de datos y nos devuelve todos los videojuegos
    override fun getVideojuegos(): List<Videojuego> = Repository.listaVideojuegos;
}
