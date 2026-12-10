# Ampliación de la versión 1.2: Navigation component

## Qué pedía el profesor
En la ampliación de fecha de la 1.2 hay que incorporar **Navigation component** al proyecto.
Así, cuando en la siguiente versión añadamos el menú (Navigation Drawer o Bottom), solo habrá que
añadir destinos al grafo.

## Qué he hecho

### 1. Dependencias
- `androidx.navigation:navigation-fragment-ktx`
- `androidx.navigation:navigation-ui-ktx`

### 2. Grafo de navegación: `res/navigation/nav_graph.xml`
| Destino | Fragmento | Label (título de la Toolbar) |
|---|---|---|
| `videojuegosFragment` (inicio) | `VideojuegosFragment` | Mis videojuegos |
| `detalleVideojuegoFragment` | `DetalleVideojuegoFragment` | Detalle del videojuego |

- Acción `action_videojuegos_to_detalle`: va del listado al detalle.
- Argumento `posicion` (integer) en el detalle: indica qué videojuego mostrar.

### 3. NavHostFragment en el contenedor 2
En `activity_main.xml`, el contenedor del listado vertical ahora es un
`FragmentContainerView` con `android:name="androidx.navigation.fragment.NavHostFragment"`,
`app:navGraph="@navigation/nav_graph"` y `app:defaultNavHost="true"` (el botón atrás del móvil
vuelve por el grafo). El contenedor 1 (plataformas, 20%) sigue siendo un fragmento estático.

### 4. Toolbar conectada a Navigation (`MainActivity`)
- `setSupportActionBar(toolbar)` + `setupActionBarWithNavController(navController)`:
  el título cambia solo con el `label` de cada destino y aparece la flecha de volver en el detalle.
- `onSupportNavigateUp()` llama a `navController.navigateUp()`.
- El subtítulo saluda al usuario que ha iniciado sesión.

### 5. Navegar al detalle
- `OnVideojuegoListener` tiene un nuevo método `onClickVideojuego(posicion)`.
- `ViewHVideojuego` lo llama al pulsar la tarjeta entera.
- `Controller` navega con `findNavController().navigate(R.id.action_videojuegos_to_detalle, bundleOf("posicion" to posicion))`.
- `DetalleVideojuegoFragment` lee `arguments`, pide el videojuego al DAO y lo muestra. El botón "Volver al listado" hace `navigateUp()`.

Como los datos viven en el `Repository`, al volver del detalle el listado conserva todas las altas, ediciones y borrados.

## Esquema final
```
LoginActivity ──(admin/1234)──> MainActivity (Toolbar)
                                   ├── Contenedor 1: PlataformasFragment (horizontal, 20%)
                                   └── Contenedor 2: NavHostFragment (nav_graph)
                                          ├── VideojuegosFragment (inicio: vertical + CRUD + botón +)
                                          └── DetalleVideojuegoFragment (al pulsar una tarjeta)
```
