package com.proyectoaet1.login_y_cardview.adapters

import androidx.recyclerview.widget.RecyclerView
import com.proyectoaet1.login_y_cardview.databinding.ItemVideojuegoBinding
import com.proyectoaet1.login_y_cardview.listener.OnVideojuegoListener
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
El ViewHolder es como un "marco de foto": recibe la tarjeta ya creada (binding)
y lo unico que hace es meterle dentro los datos de un videojuego.
Cuando haces scroll, el RecyclerView reutiliza los marcos y solo cambia la foto.
 */
class ViewHVideojuego(
    var binding: ItemVideojuegoBinding,
    var listener: OnVideojuegoListener
) : RecyclerView.ViewHolder(binding.root) {

    //Pinta los datos del videojuego en cada TextView de la tarjeta
    fun renderizar(videojuego: Videojuego) {
        binding.textViewItemNombre.text = videojuego.nombre;
        binding.textViewItemPlataforma.text = "Plataforma: ${videojuego.plataforma}";
        binding.textViewItemGenero.text = "Genero: ${videojuego.genero}";
        binding.textViewItemAnio.text = "Año: ${videojuego.anio}";

        setOnClickListener();  //Preparamos los botones de la tarjeta
    }

    private fun setOnClickListener() {

        //Tarjeta entera: avisamos para navegar al detalle del videojuego
        binding.root.setOnClickListener {
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                listener.onClickVideojuego(posicion);
            }
        }

        //Lapiz: igual que la papelera, pero avisamos de que queremos editar
        binding.buttonItemEditar.setOnClickListener {
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                listener.onEditarVideojuego(posicion);
            }
        }

        binding.buttonItemBorrar.setOnClickListener {
            /*
            bindingAdapterPosition nos dice que posicion de la lista ocupa ahora esta tarjeta.
            Comprobamos que no sea NO_POSITION, porque si el RecyclerView esta a mitad de
            una actualizacion la posicion puede no ser valida (como preguntar el asiento
            a alguien que se esta cambiando de sitio)
             */
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                listener.onBorrarVideojuego(posicion);  //Tocamos el "timbre"
            }
        }
    }
}
