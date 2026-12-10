package com.proyectoaet1.login_y_cardview.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.proyectoaet1.login_y_cardview.app.Controller
import com.proyectoaet1.login_y_cardview.databinding.FragmentVideojuegosBinding

/*
Fragmento con el listado vertical. Un fragmento es como una "pieza de lego" de pantalla:
la metemos dentro del MainActivity y mas adelante la podremos cambiar por otra con el menu.
 */
class VideojuegosFragment : Fragment() {

    lateinit var binding: FragmentVideojuegosBinding;
    lateinit var controller: Controller;

    //Aqui solo inflamos la vista del fragmento (igual que el setContentView de un Activity)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVideojuegosBinding.inflate(inflater, container, false);
        return binding.root;
    }

    /*
    Cuando la vista ya existe, montamos el RecyclerView y el Controller.
    OJO al orden: primero el LayoutManager, porque el Controller lo necesita para hacer scroll
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);
        initRecyclerView();
        controller = Controller(this);
        controller.setAdapter();
    }

    /*
    El LayoutManager decide COMO se colocan las tarjetas. LinearLayoutManager sin mas
    las pone una debajo de otra (vertical). Necesita el contexto del Activity: requireContext()
     */
    private fun initRecyclerView() {
        binding.recyclerViewVideojuegos.layoutManager = LinearLayoutManager(requireContext());
    }
}
