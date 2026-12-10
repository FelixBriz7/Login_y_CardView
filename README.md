# Mis Videojuegos (Login y CardView)

Proyecto de PMDM 26/27. App Android en Kotlin con login y un listado de videojuegos con CRUD.

- **Usuario de prueba:** `admin`
- **Contraseña:** `1234`

## Documentación de cada versión

| Versión | Qué añade | Documento |
|---|---|---|
| 1.0 | Planificación, login y pantalla con CardView | (rama `feature`, commits anteriores) |
| 1.1 | RecyclerView con borrado, clase POJO, adaptador y listener | [docs/version-1.1.md](docs/version-1.1.md) |
| 1.2 | CRUD completo con DialogFragment, repositorio en memoria, listado horizontal y registro | [docs/version-1.2.md](docs/version-1.2.md) |
| 1.2 (ampliación) | Navigation component: nav_graph, NavHostFragment, Toolbar y pantalla de detalle | [docs/version-1.2-navigation.md](docs/version-1.2-navigation.md) |

## Estructura de paquetes

```
com.proyectoaet1.login_y_cardview
├── activities   -> LoginActivity, MainActivity
├── adapters     -> Adaptadores y ViewHolders de los RecyclerView
├── app          -> Datos y lógica: Repository, InterfaceDao, DAO, Controller
├── fragment     -> Fragmentos de los listados y del detalle
│   └── dialogs  -> DialogFragment del CRUD
├── listener     -> Interfaces listener de los clicks
└── modelos      -> Clases POJO
```

`res/navigation/nav_graph.xml` contiene el grafo de Navigation component.
