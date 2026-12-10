package com.proyectoaet1.login_y_cardview.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.proyectoaet1.login_y_cardview.databinding.ActivityMainBinding

/*
Activity de la app. Sustituye al antiguo CardViewActivity de la version 1.0.
Ella no pinta la lista: solo es la "caja" donde van los fragmentos.
 */
class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos las vistas con ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater);
        setContentView(binding.root);

        /*
        En los Android nuevos la app se dibuja de borde a borde (debajo de la barra de estado).
        Con esto dejamos un margen del tamaño de las barras del sistema para que nada quede tapado
         */
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            insets;
        }

        //Recogemos el usuario que nos manda el Login y le damos la bienvenida
        val usuario = intent.getStringExtra("extra_usuario");
        binding.textViewMainBienvenida.text = "Hola $usuario, estos son tus videojuegos";
    }
}
