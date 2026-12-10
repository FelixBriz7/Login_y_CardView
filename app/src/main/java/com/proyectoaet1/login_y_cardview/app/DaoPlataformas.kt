package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Plataforma

//Mismo patron singleton que DaoVideojuegos, pero para el listado horizontal de plataformas
class DaoPlataformas private constructor() : InterfaceDaoPlataformas {

    companion object {
        val myDao: DaoPlataformas by lazy {
            DaoPlataformas();
        }
    }

    override fun getPlataformas(): List<Plataforma> = Repository.listaPlataformas;
}
