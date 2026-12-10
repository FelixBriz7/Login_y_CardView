package com.proyectoaet1.login_y_cardview.fragment.dialogs

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.proyectoaet1.login_y_cardview.databinding.DialogRegistroBinding

/*
Dialogo de registro. Es como la "hoja de inscripcion": el usuario la rellena y,
al pulsar Registrar, le devolvemos los datos al LoginActivity con la funcion onRegistrar.
De momento el Activity solo informa con un Toast (el registro de verdad llegara con Firebase en la 1.3)
 */
class DialogRegistro(
    val onRegistrar: (usuario: String, email: String, password: String) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val binding = DialogRegistroBinding.inflate(requireActivity().layoutInflater);

        val builder = AlertDialog.Builder(requireContext());
        builder.setTitle("Registro de usuario")
            .setView(binding.root)
            .setPositiveButton("Registrar") { dialog, id ->
                //Recogemos lo escrito y se lo mandamos al Activity del Login
                onRegistrar(
                    binding.editTextRegistroUsuario.text.toString().trim(),
                    binding.editTextRegistroEmail.text.toString().trim(),
                    binding.editTextRegistroPassword.text.toString().trim()
                );
            }
            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.cancel();
            };

        return builder.create();
    }
}
