package com.proyectoaet1.login_y_cardview.app

import com.proyectoaet1.login_y_cardview.modelos.Plataforma

//Contrato de acceso a datos de las plataformas. Solo necesitamos leerlas
interface InterfaceDaoPlataformas {
    fun getPlataformas(): List<Plataforma>;
}
