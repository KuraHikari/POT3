# Reservas de alojamientos vacacionales

Aplicación de consola de la práctica UD03 de Programación. Permite buscar y reservar alojamientos, gestionar una vivienda y consultar los datos del sistema desde tres perfiles.

## Requisitos

- **JDK 25**: el programa usa `IO.readln()` e `IO.println()`. Java 17 no sirve para este código.
- Una terminal con UTF-8. [Descargar Eclipse Temurin 25 para macOS o Windows](https://adoptium.net/es/temurin/releases?version=25).
- IntelliJ IDEA es opcional. Si lo usas, selecciona **JDK 25** como SDK y nivel de lenguaje del proyecto.

## Ejecutar el JAR

Desde la carpeta del proyecto, en Terminal o PowerShell:

```sh
java -version
java -jar dist/POT3.jar
```

También puedes abrir `src/Main.java` en IntelliJ IDEA y ejecutar `Main`. Usa los números del menú y pulsa Intro.

## Probar los tres perfiles

En el menú principal selecciona **4. Cargar datos de prueba**. Después elige **1. Iniciar sesión** e introduce el correo o nombre de administrador y la clave. El programa reconoce el perfil según esa cuenta. Estas cuentas son solo del ejemplo local:

| Perfil | Usuario o correo | Clave de prueba |
| --- | --- | --- |
| Usuario | `usuario@ejemplo.test` | `prueba` |
| Propietario | `propietario@ejemplo.test` | `prueba` |
| Administrador | `admin` | `prueba` |

Para probar una reserva, busca en **Jaén** con un periodo libre y entre 1 y 4 huéspedes. La vivienda de prueba cuesta **60 € por noche**. Introduce las fechas con el formato `dd/MM/yyyy`.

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

**Ejemplo de reserva.** Con los datos de prueba, busca en Jaén, entrada el 10/07/2027, dos noches y dos huéspedes. Elige la vivienda que aparece y entra en **Ver mis reservas**. A 60 € por noche, el total es 120 €.

![Ejemplo de una reserva creada](docs/capturas/reserva.png)

### Menú de propietario

1. **Ver mis viviendas en alquiler:** muestra los datos de tu vivienda.
2. **Editar mis viviendas:** crea tu vivienda si no tienes ninguna, o cambia sus datos.
3. **Ver las reservas de mis viviendas:** consulta las reservas de huéspedes.
4. **Establecer un periodo no disponible:** indica las fechas para bloquear la vivienda.
5. **Ver mi perfil:** muestra los datos de tu cuenta.
6. **Modificar mi perfil:** elige qué dato quieres cambiar.
7. **Cerrar sesión:** vuelve al menú principal.

![Menú de propietario](docs/capturas/propietario.png)

### Menú de administrador

1. **Ver todas las viviendas en alquiler:** lista las viviendas registradas.
2. **Ver todos los usuarios del sistema:** muestra los usuarios que pueden reservar.
3. **Ver todas las reservas de viviendas:** consulta las reservas de las viviendas registradas.
4. **Ver mi perfil:** muestra los datos de administración.
5. **Modificar mi perfil:** permite cambiar los datos del perfil.
6. **Cerrar sesión:** vuelve al menú principal.

![Menú de administrador](docs/capturas/administrador.png)

### Límites

Los datos se guardan en memoria y se pierden al cerrar. Esta versión admite dos usuarios con dos reservas cada uno, dos propietarios con una vivienda cada uno y dos reservas por vivienda.

## Archivos

- `src/Main.java`: arranque, menús y entrada/salida de consola.
- `src/modelos/`: Usuario, Propietario, Administrador, Vivienda y Reserva.
- `src/utils/`: menús y utilidades.
- `dist/POT3.jar`: ejecutable Java.
- `docs/capturas/`: capturas de la consola usadas en este manual.
