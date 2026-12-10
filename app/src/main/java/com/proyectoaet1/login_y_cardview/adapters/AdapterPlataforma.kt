package com.proyectoaet1.login_y_cardview.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.proyectoaet1.login_y_cardview.databinding.ItemPlataformaBinding
import com.proyectoaet1.login_y_cardview.listener.OnPlataformaListener
import com.proyectoaet1.login_y_cardview.modelos.Plataforma

//Adaptador del listado horizontal. Funciona igual que AdapterVideojuego pero con plataformas
class AdapterPlataforma(
    var listaPlataformas: List<Plataforma>,
    var listener: OnPlataformaListener
) : RecyclerView.Adapter<ViewHPlataforma>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHPlataforma {
        val binding = ItemPlataformaBinding.inflate(LayoutInflater.from(parent.context), parent, false);
        return ViewHPlataforma(binding, listener);
    }

    override fun onBindViewHolder(holder: ViewHPlataforma, position: Int) {
        holder.renderizar(listaPlataformas[position]);
    }

    override fun getItemCount(): Int = listaPlataformas.size;
}
