# Reservas de alojamientos vacacionales

Aplicación de consola de la práctica UD03 de Programación. Permite buscar y reservar alojamientos, gestionar una vivienda y consultar los datos del sistema desde tres perfiles.

## Cómo empezar

1. Instala el [JDK 25 de Eclipse Temurin](https://adoptium.net/es/temurin/releases?version=25). En un Mac con chip Apple, elige AArch64; en Windows, elige la versión que corresponda a tu ordenador.
2. En GitHub, pulsa **Code → Download ZIP** y extrae la carpeta completa.
3. Abre esa carpeta en Terminal (macOS) o PowerShell (Windows). Comprueba que `java -version` muestra Java 25 y ejecuta el JAR:

```text
java -version
java -jar dist/POT3.jar
```

Java 17 no permite ejecutar este JAR. Si prefieres usar IntelliJ IDEA, abre la carpeta del proyecto, selecciona **JDK 25** como SDK y nivel de lenguaje, y ejecuta `src/Main.java`.

Para navegar, escribe el número de la opción y pulsa **Intro**. Cuando aparezca «Pulsa para continuar», pulsa **Intro** otra vez sin escribir nada.

## Cuentas de prueba

1. En el menú principal, elige **4. Cargar datos de prueba**.
2. Pulsa **Intro** para volver al menú y elige **1. Iniciar sesión**.
3. Introduce uno de estos identificadores y su clave. El programa reconoce el perfil según la cuenta.

| Perfil | Usuario o correo | Clave de prueba |
| --- | --- | --- |
| Usuario | `usuario@ejemplo.test` | `prueba` |
| Propietario | `propietario@ejemplo.test` | `prueba` |
| Administrador | `admin` | `prueba` |

## Manual de usuario

### Menú principal

1. **Iniciar sesión:** introduce el correo o el nombre de administrador y la clave.
2. **Registrar un usuario:** crea una cuenta de huésped con sus datos.
3. **Registrar un propietario:** crea una cuenta para gestionar una vivienda.
4. **Cargar datos de prueba:** añade las cuentas de ejemplo y una vivienda en Jaén.
5. **Salir:** cierra el programa.

![Cabecera y menú principal](docs/capturas/principal.png)

### Menú de usuario

1. **Búsqueda de alojamientos:** indica la localidad, la fecha de entrada, las noches y los huéspedes. Elige el ID de una vivienda disponible para reservar, o introduce 0 para volver.
2. **Ver mis reservas:** consulta el ID, las fechas, los huéspedes y el precio de cada reserva.
3. **Modificar mis reservas:** en esta versión permite cancelar. Introduce el ID y confirma con S.
4. **Ver mi perfil:** muestra los datos de tu cuenta.
5. **Modificar mi perfil:** elige qué dato quieres cambiar.
6. **Cerrar sesión:** vuelve al menú principal.

![Menú de usuario](docs/capturas/usuario.png)

**Ejemplo de reserva**

1. Entra con la cuenta de usuario de prueba y selecciona **1. Búsqueda de alojamientos**.
2. Introduce **Jaén**, fecha de entrada **10/07/2027**, **2** noches y **2** huéspedes.
3. Introduce el **ID que muestra la consola**. Cuando aparezca «Reserva creada», pulsa Intro.
4. Abre **2. Ver mis reservas**. Verás el alojamiento, la salida el **12/07/2027** y el total de **120 €** (2 noches × 60 €).

![Ejemplo de una reserva creada](docs/capturas/reserva.png)

### Menú de propietario

1. **Ver mis viviendas en alquiler:** muestra los datos de tu vivienda.
2. **Editar mis viviendas:** crea tu vivienda si no tienes ninguna, o cambia sus datos.
3. **Ver las reservas de mis viviendas:** consulta las reservas de huéspedes.
4. **Establecer un periodo no disponible:** introduce las fechas de inicio y fin en formato `dd/MM/yyyy`. Si el periodo es inválido o coincide con una reserva, el programa no lo bloquea.
5. **Ver mi perfil:** muestra los datos de tu cuenta.
6. **Modificar mi perfil:** elige qué dato quieres cambiar.
7. **Cerrar sesión:** vuelve al menú principal.

![Menú de propietario](docs/capturas/propietario.png)

### Menú de administrador

1. **Ver todas las viviendas en alquiler:** lista las viviendas registradas.
2. **Ver todos los usuarios del sistema:** muestra las cuentas de huésped registradas.
3. **Ver todas las reservas de viviendas:** consulta las reservas de las viviendas registradas.
4. **Ver mi perfil:** muestra los datos de administración.
5. **Modificar mi perfil:** permite cambiar los datos del perfil.
6. **Cerrar sesión:** vuelve al menú principal.

![Menú de administrador](docs/capturas/administrador.png)

### Límites

Los datos se guardan en memoria y se pierden al cerrar. Esta versión admite dos usuarios con dos reservas cada uno, dos propietarios con una vivienda cada uno y dos reservas por vivienda. La búsqueda solo muestra viviendas que coinciden con la localidad, el número de huéspedes y las fechas disponibles.

## Archivos

- `src/Main.java`: arranque, menús y entrada/salida de consola.
- `src/modelos/`: Usuario, Propietario, Administrador, Vivienda y Reserva.
- `src/utils/`: menús y utilidades.
- `dist/POT3.jar`: ejecutable Java.
- `docs/capturas/`: capturas de la consola usadas en este manual.
