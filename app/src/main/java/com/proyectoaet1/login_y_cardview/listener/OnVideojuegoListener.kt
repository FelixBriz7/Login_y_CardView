package com.proyectoaet1.login_y_cardview.listener

/*
Interfaz listener. Es como un "timbre": el ViewHolder sabe cuando el usuario
pulsa un boton de la tarjeta, pero no sabe que hay que hacer. Solo toca el timbre
(llama al metodo) y quien implemente esta interfaz (el Controller) es el que abre la puerta.
 */
interface OnVideojuegoListener {

    //Se llama cuando pulsamos la papelera de una tarjeta. Le pasamos la posicion
    fun onBorrarVideojuego(posicion: Int);

    //Se llama cuando pulsamos el lapiz de una tarjeta
    fun onEditarVideojuego(posicion: Int);

    //Se llama cuando pulsamos en la tarjeta entera: nos lleva al detalle (Navigation)
    fun onClickVideojuego(posicion: Int);
}
