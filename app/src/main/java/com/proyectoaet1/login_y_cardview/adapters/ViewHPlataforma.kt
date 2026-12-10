package com.proyectoaet1.login_y_cardview.adapters

import androidx.recyclerview.widget.RecyclerView
import com.proyectoaet1.login_y_cardview.databinding.ItemPlataformaBinding
import com.proyectoaet1.login_y_cardview.listener.OnPlataformaListener
import com.proyectoaet1.login_y_cardview.modelos.Plataforma

//"Marco de foto" de cada tarjeta de plataforma del listado horizontal
class ViewHPlataforma(
    var binding: ItemPlataformaBinding,
    var listener: OnPlataformaListener
) : RecyclerView.ViewHolder(binding.root) {

    fun renderizar(plataforma: Plataforma) {
        binding.textViewPlataformaNombre.text = plataforma.nombre;
        binding.textViewPlataformaFabricante.text = plataforma.fabricante;

        //Si pulsamos en cualquier parte de la tarjeta, tocamos el timbre con su posicion
        binding.root.setOnClickListener {
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                listener.onClickPlataforma(posicion);
            }
        }
    }
}
