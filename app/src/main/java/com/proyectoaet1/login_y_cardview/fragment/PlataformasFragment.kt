package com.proyectoaet1.login_y_cardview.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.proyectoaet1.login_y_cardview.adapters.AdapterPlataforma
import com.proyectoaet1.login_y_cardview.app.DaoPlataformas
import com.proyectoaet1.login_y_cardview.databinding.FragmentPlataformasBinding
import com.proyectoaet1.login_y_cardview.listener.OnPlataformaListener

/*
Fragmento 1: el listado HORIZONTAL de plataformas que va arriba del todo.
Como solo muestra datos (no tiene CRUD), no le hace falta un Controller: lo montamos aqui mismo.
El fragmento implementa OnPlataformaListener, asi que el mismo "abre la puerta" al pulsar una tarjeta.
 */
class PlataformasFragment : Fragment(), OnPlataformaListener {

    lateinit var binding: FragmentPlataformasBinding;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPlataformasBinding.inflate(inflater, container, false);
        return binding.root;
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);

        /*
        La clave del listado horizontal: LinearLayoutManager con HORIZONTAL.
        El ultimo parametro (false) es para que no salga al reves (de derecha a izquierda)
         */
        binding.recyclerViewPlataformas.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false);

        binding.recyclerViewPlataformas.adapter =
            AdapterPlataforma(DaoPlataformas.myDao.getPlataformas(), this);
    }

    //Al pulsar una plataforma, de momento solo informamos con un Toast
    override fun onClickPlataforma(posicion: Int) {
        val plataforma = DaoPlataformas.myDao.getPlataformas()[posicion];
        Toast.makeText(requireContext(), "${plataforma.nombre} de ${plataforma.fabricante}", Toast.LENGTH_SHORT).show();
    }
}
