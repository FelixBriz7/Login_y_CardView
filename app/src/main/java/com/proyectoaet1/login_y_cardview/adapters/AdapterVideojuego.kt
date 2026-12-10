package com.proyectoaet1.login_y_cardview.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.proyectoaet1.login_y_cardview.databinding.ItemVideojuegoBinding
import com.proyectoaet1.login_y_cardview.listener.OnVideojuegoListener
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El Adaptador es el "puente" entre la lista de datos y el RecyclerView.
El RecyclerView le pregunta: ¿cuantos hay?, ¿como creo una tarjeta? y ¿que pongo en la tarjeta X?
 */
class AdapterVideojuego(
    var listaVideojuegos: MutableList<Videojuego>,
    var listener: OnVideojuegoListener
) : RecyclerView.Adapter<ViewHVideojuego>() {

    //Crea una tarjeta nueva inflando item_videojuego.xml (solo se llama las veces justas)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHVideojuego {
        val layoutInflater = LayoutInflater.from(parent.context);
        val binding = ItemVideojuegoBinding.inflate(layoutInflater, parent, false);
        return ViewHVideojuego(binding, listener);
    }

    //Mete los datos del videojuego de la posicion indicada dentro de la tarjeta
    override fun onBindViewHolder(holder: ViewHVideojuego, position: Int) {
        holder.renderizar(listaVideojuegos[position]);
    }

    //Le dice al RecyclerView cuantas tarjetas tiene que pintar
    override fun getItemCount(): Int = listaVideojuegos.size;
}
