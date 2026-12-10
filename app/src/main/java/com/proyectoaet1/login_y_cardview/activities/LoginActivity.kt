package com.proyectoaet1.login_y_cardview.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.proyectoaet1.login_y_cardview.databinding.ActivityLoginBinding
import com.proyectoaet1.login_y_cardview.fragment.dialogs.DialogRegistro

class LoginActivity : AppCompatActivity() {

    //Componentes con ViewBinding
    private lateinit var loginBinding: ActivityLoginBinding;

    /*
    Constantes con el usuario y la contraseña correctos. El profesor dice que de momento
    los datos del login pueden ir en la misma clase. Mas adelante iran a Firebase
     */

    private val MYUSER = "admin";
    private val MYPASS = "1234";

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos las vistas
        loginBinding = ActivityLoginBinding.inflate(layoutInflater);
        setContentView(loginBinding.root);

        //Boton Validar: ahora solo llama a iniciarLogin, que es quien hace todo el trabajo
        loginBinding.buttonLoginValidar.setOnClickListener {
            iniciarLogin();
        }

        //Boton Registrarse: abre el dialogo de registro
        loginBinding.buttonLoginRegistro.setOnClickListener {
            abrirRegistro();
        }

    }

    /*
    iniciarLogin es el "portero de la discoteca": recoge lo que ha escrito el usuario
    (quitando espacios con trim), le pregunta a estaLogeado si puede pasar y actua segun la respuesta
     */
    private fun iniciarLogin() {

        val usuario = loginBinding.editTextLoginUsuario.text.toString().trim();
        val password = loginBinding.editTextLoginPassword.text.toString().trim();

        if (estaLogeado(usuario, password)) {

            //Validacion correcta: Intent explicito hacia MainActivity y le pasamos el usuario
            val intent = Intent(this, MainActivity::class.java);
            intent.putExtra("extra_usuario", usuario);

            //Con estos flags evitamos duplicar pantallas: si la Activity ya
            //estaba abierta se reutiliza en vez de crear otra encima
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);

        } else {

            //Validacion incorrecta: avisamos con un Toast y nos quedamos en el login
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();

        }
    }

    //estaLogeado es la "lista de invitados": devuelve true si el usuario y la contraseña coinciden
    private fun estaLogeado(usuario: String, password: String): Boolean {
        return usuario == MYUSER && password == MYPASS;
    }

    /*
    Mostramos el DialogFragment de registro. Desde un Activity el "encargado" de los
    fragmentos es supportFragmentManager. Los datos que escribe el usuario nos llegan
    aqui, al Activity del Login, y de momento solo informamos con un Toast
     */
    private fun abrirRegistro() {
        val dialog = DialogRegistro { usuario, email, password ->
            if (usuario.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Registro cancelado: faltan datos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Usuario $usuario registrado con el email $email", Toast.LENGTH_LONG).show();
            }
        };
        dialog.show(supportFragmentManager, "Registro");
    }
}
