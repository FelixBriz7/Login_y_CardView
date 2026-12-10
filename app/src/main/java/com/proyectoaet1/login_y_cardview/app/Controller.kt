package com.proyectoaet1.login_y_cardview.app

import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import com.proyectoaet1.login_y_cardview.R
import androidx.recyclerview.widget.LinearLayoutManager
import com.proyectoaet1.login_y_cardview.adapters.AdapterVideojuego
import com.proyectoaet1.login_y_cardview.fragment.VideojuegosFragment
import com.proyectoaet1.login_y_cardview.fragment.dialogs.DialogBorrarVideojuego
import com.proyectoaet1.login_y_cardview.fragment.dialogs.DialogVideojuego
import com.proyectoaet1.login_y_cardview.listener.OnVideojuegoListener
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El Controller es el "jefe de obra" del listado: pide los datos al DAO, crea el adaptador
y decide que pasa cuando el usuario pulsa algo. El Fragment solo pone la pantalla.

Implementa OnVideojuegoListener, asi que es el que "abre la puerta" cuando el ViewHolder toca el timbre.
Todas las operaciones del CRUD pasan por el DAO, que es quien toca el Repository.
 */
class Controller(val fragment: VideojuegosFragment) : OnVideojuegoListener {

    lateinit var listaVideojuegos: MutableList<Videojuego>;  //La misma lista que tiene el Repository
    lateinit var adapterVideojuego: AdapterVideojuego;
    private lateinit var layoutManager: LinearLayoutManager;   //Lo usamos para movernos (scroll) a un juego

    init {
        initData();
    }

    private fun initData() {
        //Guardamos el LayoutManager del RecyclerView para poder hacer scroll despues de añadir o editar
        layoutManager = fragment.binding.recyclerViewVideojuegos.layoutManager as LinearLayoutManager;
        listaVideojuegos = DaoVideojuegos.myDao.getVideojuegos();
        initOnClickListener();
    }

    //El boton flotante + abre el dialogo de crear
    private fun initOnClickListener() {
        fragment.binding.fabAnadirVideojuego.setOnClickListener {
            addVideojuego();
        }
    }

    //Creamos el adaptador y se lo enchufamos al RecyclerView del fragmento
    fun setAdapter() {
        adapterVideojuego = AdapterVideojuego(listaVideojuegos, this);  //"this" es el listener (este Controller)
        fragment.binding.recyclerViewVideojuegos.adapter = adapterVideojuego;
    }

    // ---------------- ALTA (C) ----------------

    /*
    Abrimos el dialogo en blanco (null = no hay juego que editar).
    Para lanzar un DialogFragment desde un fragmento necesitamos su parentFragmentManager
    (el "encargado" de los fragmentos)
     */
    private fun addVideojuego() {
        val dialog = DialogVideojuego(null) { videojuegoNuevo ->
            okOnNuevoVideojuego(videojuegoNuevo);
        };
        dialog.show(fragment.parentFragmentManager, "Nuevo videojuego");
    }

    private fun okOnNuevoVideojuego(videojuego: Videojuego) {
        DaoVideojuegos.myDao.addVideojuego(videojuego);                      //Lo guardamos en el repositorio
        adapterVideojuego.notifyItemInserted(listaVideojuegos.lastIndex);    //Avisamos solo de la nueva posicion
        layoutManager.scrollToPositionWithOffset(listaVideojuegos.lastIndex, 20);  //Bajamos hasta el
        Toast.makeText(fragment.requireContext(), "Videojuego añadido", Toast.LENGTH_SHORT).show();
    }

    // ---------------- EDICION (U) ----------------

    //Abrimos el MISMO dialogo, pero relleno con el juego que se ha pulsado
    override fun onEditarVideojuego(posicion: Int) {
        val dialog = DialogVideojuego(listaVideojuegos[posicion]) { videojuegoEditado ->
            okOnEditarVideojuego(posicion, videojuegoEditado);
        };
        dialog.show(fragment.parentFragmentManager, "Editar videojuego");
    }

    private fun okOnEditarVideojuego(posicion: Int, videojuego: Videojuego) {
        DaoVideojuegos.myDao.updateVideojuego(posicion, videojuego);
        adapterVideojuego.notifyItemChanged(posicion);  //Solo se repinta esa tarjeta
        layoutManager.scrollToPositionWithOffset(posicion, 20);
        Toast.makeText(fragment.requireContext(), "Videojuego actualizado", Toast.LENGTH_SHORT).show();
    }

    // ---------------- BORRADO (D) ----------------

    //Antes de borrar mostramos el dialogo de confirmacion
    override fun onBorrarVideojuego(posicion: Int) {
        val dialog = DialogBorrarVideojuego(posicion, listaVideojuegos[posicion].nombre) { pos ->
            okOnBorrarVideojuego(pos);
        };
        dialog.show(fragment.parentFragmentManager, "Borrar videojuego");
    }

    //El usuario ha dicho que si: lo quitamos del repositorio y avisamos SOLO a esa posicion
    private fun okOnBorrarVideojuego(posicion: Int) {
        DaoVideojuegos.myDao.deleteVideojuego(posicion);
        adapterVideojuego.notifyItemRemoved(posicion);
        //Los Toast necesitan el contexto del Activity, por eso usamos requireContext()
        Toast.makeText(fragment.requireContext(), "Videojuego borrado", Toast.LENGTH_SHORT).show();
    }

    // ---------------- NAVEGACION AL DETALLE ----------------

    /*
    Al pulsar una tarjeta usamos Navigation component: le pedimos al NavController del fragmento
    que siga la "linea" action_videojuegos_to_detalle del nav_graph, y en la "mochila" (Bundle)
    le metemos la posicion del juego para que el detalle sepa cual mostrar
     */
    override fun onClickVideojuego(posicion: Int) {
        fragment.findNavController().navigate(
            R.id.action_videojuegos_to_detalle,
            bundleOf("posicion" to posicion)
        );
    }
}
