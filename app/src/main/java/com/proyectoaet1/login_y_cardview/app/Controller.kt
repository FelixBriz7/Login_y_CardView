package com.proyectoaet1.login_y_cardview.app

import android.widget.Toast
import com.proyectoaet1.login_y_cardview.adapters.AdapterVideojuego
import com.proyectoaet1.login_y_cardview.fragment.VideojuegosFragment
import com.proyectoaet1.login_y_cardview.fragment.dialogs.DialogBorrarVideojuego
import com.proyectoaet1.login_y_cardview.listener.OnVideojuegoListener
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El Controller es el "jefe de obra" del listado: pide los datos al DAO, crea el adaptador
y decide que pasa cuando el usuario pulsa algo. El Fragment solo pone la pantalla.

Implementa OnVideojuegoListener, asi que es el que "abre la puerta" cuando el ViewHolder toca el timbre.
 */
class Controller(val fragment: VideojuegosFragment) : OnVideojuegoListener {

    lateinit var listaVideojuegos: MutableList<Videojuego>;  //Copia de los datos que podemos modificar
    lateinit var adapterVideojuego: AdapterVideojuego;

    init {
        initData();
    }

    //Le pedimos al DAO todos los videojuegos y los pasamos a una lista mutable (para poder borrar)
    private fun initData() {
        listaVideojuegos = DaoVideojuegos.myDao.getVideojuegos().toMutableList();
    }

    //Creamos el adaptador y se lo enchufamos al RecyclerView del fragmento
    fun setAdapter() {
        adapterVideojuego = AdapterVideojuego(listaVideojuegos, this);  //"this" es el listener (este Controller)
        fragment.binding.recyclerViewVideojuegos.adapter = adapterVideojuego;
    }

    /*
    El ViewHolder nos avisa de que han pulsado la papelera. Antes de borrar mostramos
    el dialogo de confirmacion. Para lanzar un DialogFragment desde un fragmento
    necesitamos su parentFragmentManager (el "encargado" de los fragmentos)
     */
    override fun onBorrarVideojuego(posicion: Int) {
        val dialog = DialogBorrarVideojuego(posicion, listaVideojuegos[posicion].nombre) { pos ->
            okOnBorrarVideojuego(pos);
        };
        dialog.show(fragment.parentFragmentManager, "Borrar videojuego");
    }

    //El usuario ha dicho que si: lo quitamos de la lista y avisamos SOLO a esa posicion del adaptador
    private fun okOnBorrarVideojuego(posicion: Int) {
        listaVideojuegos.removeAt(posicion);
        adapterVideojuego.notifyItemRemoved(posicion);
        //Los Toast necesitan el contexto del Activity, por eso usamos requireContext()
        Toast.makeText(fragment.requireContext(), "Videojuego borrado", Toast.LENGTH_SHORT).show();
    }
}
