# Versión 1.2: CRUD completo con DialogFragment y repositorio en memoria

## Qué pedía el profesor
- CRUD completo (alta, edición y borrado) en memoria y a partir de un repositorio.
- DialogFragment para insertar y editar (se puede reutilizar el mismo).
- Botón flotante **+** dentro del fragmento que abre el diálogo de crear.
- Dos listados, cada uno en su fragmento: uno **horizontal arriba** (máximo 20% de la altura) y uno **vertical con el CRUD**.
- Registro con un diálogo desde el Login que, de momento, solo informa con un Toast.

## Qué he hecho

### 1. Repositorio en memoria con CRUD
- `Repository.listaVideojuegos` ahora es una `MutableList`.
- `InterfaceDao` define las 4 operaciones: `getVideojuegos`, `addVideojuego`, `updateVideojuego`, `deleteVideojuego`.
- `DaoVideojuegos` las implementa tocando el Repository. El `Controller` ya no modifica la lista por su cuenta:
  todo pasa por el DAO, y luego avisa al adaptador (`notifyItemInserted`, `notifyItemChanged`, `notifyItemRemoved`).
- Como la lista vive en el Repository (un `object`), los cambios se mantienen mientras la app esté abierta,
  aunque el fragmento se vuelva a crear.

### 2. DialogFragment reutilizable para alta y edición
`fragment/dialogs/DialogVideojuego` recibe un `Videojuego?`:
- `null` → diálogo **"Nuevo videojuego"** en blanco.
- un videojuego → diálogo **"Editar videojuego"** con los campos rellenos.

Valida que no haya campos vacíos y que el año sea un número (`toIntOrNull`). Si algo falla, avisa con un Toast.
Layout: `dialog_videojuego.xml`.

### 3. Botón flotante +
`FloatingActionButton` en `fragment_videojuegos.xml`. El `Controller` le pone el listener que abre el diálogo de alta.

### 4. Botón editar en cada tarjeta
`item_videojuego.xml` tiene ahora un lápiz además de la papelera. `OnVideojuegoListener` tiene `onEditarVideojuego(posicion)`.

### 5. Segundo listado: horizontal de plataformas
- POJO `modelos/Plataforma` (`nombre`, `fabricante`).
- `InterfaceDaoPlataformas` + `DaoPlataformas` (singleton).
- `AdapterPlataforma` + `ViewHPlataforma` + `item_plataforma.xml`.
- `listener/OnPlataformaListener`: al pulsar una plataforma sale un Toast.
- `fragment/PlataformasFragment` usa `LinearLayoutManager(..., HORIZONTAL, false)`.

### 6. Dos contenedores de fragmentos en MainActivity
`activity_main.xml` usa un `LinearLayoutCompat` vertical con dos `FragmentContainerView`:
- Fragmento 1 (plataformas) con `layout_weight="1"`.
- Fragmento 2 (videojuegos) con `layout_weight="4"`.

1 de 5 partes = **20%** de la altura, como pide el enunciado (misma técnica que el ejemplo de los apuntes).

### 7. Registro
Botón "¿No tienes cuenta? Regístrate" en el login → `fragment/dialogs/DialogRegistro` (usuario, email, contraseña).
Los datos vuelven al `LoginActivity` con una función y se informa con un Toast.

## Esquema
```
LoginActivity ──(admin/1234)──> MainActivity
                                   ├── Contenedor 1: PlataformasFragment (horizontal, 20%)
                                   └── Contenedor 2: VideojuegosFragment (vertical + CRUD + botón +)
```
