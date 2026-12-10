package com.proyectoaet1.login_y_cardview.fragment.dialogs

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

/*
Dialogo de confirmacion antes de borrar. Es el "¿Estas seguro?" que evita
borrar un juego por un dedazo. Si dice que si, llamamos a la funcion que nos pasan.
 */
class DialogBorrarVideojuego(
    val posicion: Int,
    val nombre: String,
    val onBorrarConfirmado: (Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val builder = AlertDialog.Builder(requireContext());
        builder.setTitle("Borrar videojuego")
            .setMessage("¿Seguro que quieres borrar $nombre?")
            .setPositiveButton("Si") { dialog, id ->
                onBorrarConfirmado(posicion);  //Avisamos al Controller para que lo borre
            }
            .setNegativeButton("No") { dialog, id ->
                dialog.dismiss();  //Cerramos y no pasa nada
            };

        return builder.create();
    }
}
