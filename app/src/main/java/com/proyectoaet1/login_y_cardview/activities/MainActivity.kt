package com.proyectoaet1.login_y_cardview.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import com.proyectoaet1.login_y_cardview.R
import com.proyectoaet1.login_y_cardview.databinding.ActivityMainBinding

/*
Activity de la app. Sustituye al antiguo CardViewActivity de la version 1.0.
Ella no pinta las listas: solo es la "caja" donde van los dos contenedores de fragmentos.
 */
class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding;
    private lateinit var navController: NavController;  //El "conductor" que nos mueve entre fragmentos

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

        initNavigation();

        //Recogemos el usuario que nos manda el Login y lo ponemos debajo del titulo
        val usuario = intent.getStringExtra("extra_usuario");
        binding.toolbarMain.subtitle = "Hola, $usuario";
    }

    /*
    Preparamos Navigation component:
    1. Usamos nuestra Toolbar como barra de la app (setSupportActionBar).
    2. Buscamos el NavHostFragment del layout y le pedimos su NavController.
    3. setupActionBarWithNavController hace que el titulo de la Toolbar sea el "label" de cada
       destino del nav_graph y que salga la flecha de volver cuando no estamos en el inicio.
     */
    private fun initNavigation() {
        setSupportActionBar(binding.toolbarMain);
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.navHost_main) as NavHostFragment;
        navController = navHostFragment.navController;
        setupActionBarWithNavController(navController);
    }

    //Cuando pulsamos la flecha de la Toolbar, le decimos al NavController que vuelva atras
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}
