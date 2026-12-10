package com.proyectoaet1.login_y_cardview.fragment.dialogs

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.proyectoaet1.login_y_cardview.databinding.DialogVideojuegoBinding
import com.proyectoaet1.login_y_cardview.modelos.Videojuego

/*
Dialogo REUTILIZABLE para dar de alta y para editar (el profesor dice que se puede reutilizar).
Es como un formulario de papel: si nos dan un videojuego (editar), lo rellenamos con sus datos;
si nos dan null (alta), sale en blanco.

- videojuegoAEditar: el juego a editar, o null si es un alta.
- onAceptar: la funcion que llamamos con el juego nuevo/editado cuando el usuario pulsa Guardar.
 */
class DialogVideojuego(
    val videojuegoAEditar: Videojuego?,
    val onAceptar: (Videojuego) -> Unit
) : DialogFragment() {

    lateinit var binding: DialogVideojuegoBinding;

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        //Inflamos el layout del formulario con ViewBinding
        binding = DialogVideojuegoBinding.inflate(requireActivity().layoutInflater);

        //Si es una edicion, rellenamos los campos con los datos actuales
        if (videojuegoAEditar != null) {
            binding.editTextDialogNombre.setText(videojuegoAEditar.nombre);
            binding.editTextDialogPlataforma.setText(videojuegoAEditar.plataforma);
            binding.editTextDialogGenero.setText(videojuegoAEditar.genero);
            binding.editTextDialogAnio.setText(videojuegoAEditar.anio.toString());
        }

        //El titulo cambia segun sea alta o edicion
        val titulo = if (videojuegoAEditar == null) "Nuevo videojuego" else "Editar videojuego";

        val builder = AlertDialog.Builder(requireContext());
        builder.setTitle(titulo)
            .setView(binding.root)
            .setPositiveButton("Guardar") { dialog, id ->

                val videojuego = recuperarDatos();

                //Si falta algun dato, avisamos y no guardamos nada
                if (videojuego == null) {
                    Toast.makeText(requireContext(), "Rellena todos los campos (el año con numeros)", Toast.LENGTH_LONG).show();
                    dialog.cancel();
                } else {
                    onAceptar(videojuego);  //Se lo pasamos al Controller
                }
            }
            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.cancel();
            };

        return builder.create();
    }

    /*
    Lee los EditText y monta un Videojuego nuevo. Si algun campo esta vacio
    o el año no es un numero, devuelve null (como decir "formulario mal rellenado")
     */
    private fun recuperarDatos(): Videojuego? {
        val nombre = binding.editTextDialogNombre.text.toString().trim();
        val plataforma = binding.editTextDialogPlataforma.text.toString().trim();
        val genero = binding.editTextDialogGenero.text.toString().trim();
        val anio = binding.editTextDialogAnio.text.toString().trim().toIntOrNull();  //null si no es un numero

        if (nombre.isEmpty() || plataforma.isEmpty() || genero.isEmpty() || anio == null) {
            return null;
        }
        return Videojuego(nombre, plataforma, genero, anio);
    }
}
