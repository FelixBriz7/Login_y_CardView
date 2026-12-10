package com.proyectoaet1.login_y_cardview.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.proyectoaet1.login_y_cardview.app.DaoVideojuegos
import com.proyectoaet1.login_y_cardview.databinding.FragmentDetalleVideojuegoBinding

/*
Fragmento de detalle. Es un destino del nav_graph: no lo metemos a mano en ningun
contenedor, es Navigation quien lo pone dentro del NavHostFragment cuando pulsamos una tarjeta.
 */
class DetalleVideojuegoFragment : Fragment() {

    lateinit var binding: FragmentDetalleVideojuegoBinding;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetalleVideojuegoBinding.inflate(inflater, container, false);
        return binding.root;
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);

        /*
        Abrimos la "mochila" (arguments) que nos ha mandado el Controller al navegar
        y sacamos la posicion. Con ella le pedimos el videojuego al DAO
         */
        val posicion = arguments?.getInt("posicion") ?: 0;
        val lista = DaoVideojuegos.myDao.getVideojuegos();

        //Por si acaso la posicion ya no existe (no deberia pasar), volvemos atras sin romper la app
        if (posicion !in lista.indices) {
            findNavController().navigateUp();
            return;
        }

        val videojuego = lista[posicion];
        binding.textViewDetalleNombre.text = videojuego.nombre;
        binding.textViewDetallePlataforma.text = "Plataforma: ${videojuego.plataforma}";
        binding.textViewDetalleGenero.text = "Genero: ${videojuego.genero}";
        binding.textViewDetalleAnio.text = "Año: ${videojuego.anio}";

        //Boton volver: le pedimos al NavController que vuelva a la estacion anterior (el listado)
        binding.buttonDetalleVolver.setOnClickListener {
            findNavController().navigateUp();
        }
    }
}
