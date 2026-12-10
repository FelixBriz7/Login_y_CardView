# Versión 1.1: RecyclerView con borrado

## Qué pedía el profesor
Utilizar un RecyclerView con posibilidad de borrar, con nuestras propias clases POJO y adaptadores.
Crear la estructura de paquetes `activities`, `adapters`, `app`, `fragment`, `listener` y `modelos`,
y meter el RecyclerView dentro de un fragmento (así, cuando llegue el menú, será "coser y cantar").

## Qué he hecho

1. **Temática propia: videojuegos.** El ejemplo del profesor usa hoteles; yo uso videojuegos.
2. **Clase POJO `modelos/Videojuego`** con `nombre`, `plataforma`, `genero` y `anio`.
3. **Datos en memoria** (paquete `app`):
   - `Repository`: un `object` con la lista inicial de 8 videojuegos.
   - `InterfaceDao`: el contrato de acceso a datos.
   - `DaoVideojuegos`: singleton con constructor privado y `by lazy` que devuelve los datos del Repository.
4. **Listener propio** (`listener/OnVideojuegoListener`): interfaz con `onBorrarVideojuego(posicion)`.
   El ViewHolder llama a este método y el `Controller` lo implementa.
5. **Adaptador** (`adapters/AdapterVideojuego` y `adapters/ViewHVideojuego`):
   infla `item_videojuego.xml` (un CardView) con ViewBinding y pinta los datos.
   El ViewHolder comprueba `bindingAdapterPosition != NO_POSITION` antes de avisar.
6. **Fragmento** (`fragment/VideojuegosFragment`): contiene el RecyclerView con un `LinearLayoutManager`
   vertical y crea el `Controller`.
7. **Controller** (`app/Controller`): pide los datos al DAO, crea el adaptador y gestiona el borrado.
8. **Borrado con confirmación** (`fragment/dialogs/DialogBorrarVideojuego`): un `DialogFragment` que pregunta
   "¿Seguro?". Si se acepta, se hace `removeAt` en la lista y `notifyItemRemoved(posicion)`.
9. **Login mejorado**: `LoginActivity` ahora tiene `iniciarLogin()` y `estaLogeado()`. Si falla, sale un Toast
   y se queda en el login; si va bien, un Intent lanza `MainActivity`.
10. `CardViewActivity` de la 1.0 se sustituye por `MainActivity`, que contiene el fragmento.

## Dependencias añadidas
- `androidx.recyclerview:recyclerview`
- `androidx.fragment:fragment-ktx`

## Flujo
`LoginActivity` → (admin / 1234) → `MainActivity` → `VideojuegosFragment` (RecyclerView) → papelera → diálogo → borrado.
