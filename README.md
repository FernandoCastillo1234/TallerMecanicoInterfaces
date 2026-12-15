# Taller AutoPlus

Aplicación de escritorio en JavaFX para que el personal del Taller AutoPlus gestione los vehículos que atiende y sus reparaciones.

Autor: Fernando Castillo Machado

Los datos viven solo en memoria: al arrancar se cargan vehículos de ejemplo y los cambios se pierden al cerrar la aplicación.

## Requisitos

- JDK 21 o superior
- Maven (se incluye el wrapper `mvnw`, no hace falta instalarlo)

## Ejecución

Desde IntelliJ IDEA: abrir el proyecto y ejecutar la clase `Launcher`.

Desde la terminal, en la carpeta del proyecto:

```
./mvnw clean javafx:run
```

En Windows:

```
mvnw.cmd clean javafx:run
```

## Ventanas

| Ventana | Historias | Qué hace |
|---|---|---|
| Principal | H1, H2, H3, H4 | Listado de vehículos, búsqueda por matrícula y filtro por tipo, baja con confirmación y resumen por tipo con el total facturado |
| Alta de vehículo | H5 | Formulario con validación: matrícula, tipo y propietario obligatorios, el teléfono solo admite números y no se repiten matrículas |
| Ficha de vehículo | H6, H7, H8 | Datos del vehículo, historial de reparaciones, registro de reparaciones nuevas y totales del vehículo |

Navegación:

- Principal → Nuevo vehículo → Alta → Guardar / Cancelar → Principal
- Principal → Ver ficha (o doble clic en una fila) → Ficha → Cerrar → Principal
- Principal → Eliminar → confirmación

## Estructura

```
src/main/java/org/example/examen1interfaces
├── Launcher.java            punto de entrada
├── TallerApp.java           arranque de JavaFX (icono y ventana principal)
├── common
│   ├── AppContext.java      vehículo seleccionado compartido entre ventanas
│   └── SceneNavigator.java  cambio de escena e inyección de TallerDatos en los controladores
├── controllers              MainController, AltaController, FichaController
├── data
│   └── TallerDatos.java     capa de datos en memoria y datos de ejemplo
└── models                   Vehiculo, Reparacion

src/main/resources/org/example/examen1interfaces
├── style.css                hoja de estilos común
├── images                   logo e icono
└── views                    cabecera, main-view, alta-view, ficha-view
```

## Manual de estilo aplicado

- Colores: azul `#1F3A5F` en cabeceras, botones y tablas; amarillo `#F5B700` en las acciones principales y la fila seleccionada.
- Tipografía: Segoe UI en toda la aplicación; títulos a 22 pt en negrita, subtítulos a 16 pt y texto a 14 pt.
- Cabecera común en las tres ventanas con el logo «Taller AutoPlus» (56 px de alto) y el nombre del autor; el logo también es el icono de las ventanas.
