import java.time.LocalDate;
import java.time.YearMonth;
import modelos.Administrador;
import modelos.Propietario;
import modelos.Usuario;
import modelos.Vivienda;
import utils.Menus;
import utils.Utils;

public class Main {

    public static void main(String[] args) {
        //creamos los objetos
        Usuario usuario1 = null, usuario2 = null, usuarioPrueba = null;
        Propietario propietario1 = null, propietario2 = null, propietarioPrueba = null;
        Administrador administrador = null;

        //declaramos variables
        int opcionPrincipal;

        //mostramos la cabecera
        IO.println("""



                ░█▀▄░█▀▀░█▀▀░█▀▀░█▀▄░█░█░█▀█░█▀▀░
                ░█▀▄░█▀▀░▀▀█░█▀▀░█▀▄░▀▄▀░█▀█░▀▀█░
                ░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀░▀░░▀░░▀░▀░▀▀▀░
                    ALOJAMIENTOS VACACIONALES

                """);

        do {
            IO.println(Menus.menuPrincipal());
            String entradaPrincipal = IO.readln("Introduce una opción: ");
            opcionPrincipal = 5;
            if (entradaPrincipal != null) {
                entradaPrincipal = entradaPrincipal.trim();
                opcionPrincipal = 0;
                if (entradaPrincipal.length() == 1 && entradaPrincipal.charAt(0) >= '0' && entradaPrincipal.charAt(0) <= '9') {
                    opcionPrincipal = entradaPrincipal.charAt(0) - '0';
                }
            }
            switch (opcionPrincipal) {
                case 1: // 1. Iniciar sesión
                case 4: {// 4. Cargar datos de prueba
                    String identificador = null, clave = null;
                    int perfilPrueba = 0;
                    if (opcionPrincipal == 4) {
                        //cargamos los datos de prueba en los huecos libres
                        if (usuarioPrueba == null && (usuario1 == null || usuario2 == null)) {
                            usuarioPrueba = new Usuario("usuario@ejemplo.test", "Usuario", "prueba", "Prueba", "600000001");
                            if (usuario1 == null) usuario1 = usuarioPrueba;
                            else usuario2 = usuarioPrueba;
                        }
                        if (propietarioPrueba == null && (propietario1 == null || propietario2 == null)) {
                            propietarioPrueba = new Propietario("Propietario", "Prueba",
                                    "propietario@ejemplo.test", "prueba", "600000002");
                            propietarioPrueba.crearVivienda("Casa de prueba", "Jaén", "Calle de prueba, 1", 4, 60);
                            if (propietario1 == null) propietario1 = propietarioPrueba;
                            else propietario2 = propietarioPrueba;
                        }
                        if (administrador == null) administrador = new Administrador("admin", "Prueba", "prueba");

                        //elegimos el perfil sin pedir la clave
                        String entradaPrueba;
                        do {
                            IO.println(Menus.menuPrueba());
                            entradaPrueba = IO.readln("Introduce una opción: ");
                            perfilPrueba = 0;
                            if (entradaPrueba != null) {
                                entradaPrueba = entradaPrueba.trim();
                                perfilPrueba = -1;
                                if (entradaPrueba.length() == 1 && entradaPrueba.charAt(0) >= '0'
                                        && entradaPrueba.charAt(0) <= '3') {
                                    perfilPrueba = entradaPrueba.charAt(0) - '0';
                                }
                                if (perfilPrueba == -1) IO.println("Opción no válida.");
                            }
                        } while (perfilPrueba == -1);
                        if (entradaPrueba == null) opcionPrincipal = 5;
                    } else {
                        //pedimos las credenciales
                        identificador = IO.readln("Correo o nombre de administrador: ");
                        clave = IO.readln("Clave: ");
                    }

                    if (opcionPrincipal == 1
                            && (identificador == null || clave == null || identificador.isEmpty() || clave.isEmpty())) {
                        IO.println("Credenciales incorrectas.");
                    } else if (opcionPrincipal == 1 || perfilPrueba > 0) {
                        Usuario usuarioActivo = null;
                        Propietario propietarioActivo = null;
                        Administrador adminActivo = null;

                        //buscamos el perfil
                        if (opcionPrincipal == 4) {
                            switch (perfilPrueba) {
                                case 1: // Usuario de prueba
                                    usuarioActivo = usuarioPrueba;
                                    break;
                                case 2: // Propietario de prueba
                                    propietarioActivo = propietarioPrueba;
                                    break;
                                case 3: // Administrador de prueba
                                    adminActivo = administrador;
                                    break;
                            }
                        } else if (usuario1 != null && usuario1.validarCredenciales(identificador, clave)) {
                            usuarioActivo = usuario1;
                        } else if (usuario2 != null && usuario2.validarCredenciales(identificador, clave)) {
                            usuarioActivo = usuario2;
                        } else if (propietario1 != null && identificador.equals(propietario1.getEmail())
                                && clave.equals(propietario1.getClave())) {
                            propietarioActivo = propietario1;
                        } else if (propietario2 != null && identificador.equals(propietario2.getEmail())
                                && clave.equals(propietario2.getClave())) {
                            propietarioActivo = propietario2;
                        } else if (administrador != null && administrador.validarCredenciales(identificador, clave)) {
                            adminActivo = administrador;
                        }

                        //abrimos el menú del perfil
                        if (usuarioActivo != null) {
                            int opcionUsuario;
                            //abrimos el menú de la sesión
                            Utils.cargando();
                            Utils.limpiaPantalla();
                            do {
                                IO.println(Menus.menuUsuario());
                                String entrada = IO.readln("Introduce una opción: ");
                                opcionUsuario = 6;
                                if (entrada != null) {
                                    entrada = entrada.trim();
                                    opcionUsuario = 0;
                                    if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
                                        opcionUsuario = entrada.charAt(0) - '0';
                                    }
                                }
                                switch (opcionUsuario) {
                                    case 1: {// 1. Buscar alojamientos
                                        //pedimos los datos de la estancia
                                        String localidad = IO.readln("Localidad: ");
                                        String fechaEntradaTexto = IO.readln("Fecha de entrada (dd/mm/aaaa): ");
                                        LocalDate fechaEntrada = null;
                                        //comprobamos el formato de la fecha
                                        boolean fechaEntradaValida = fechaEntradaTexto != null && fechaEntradaTexto.length() == 10;
                                        for (int posicion = 0; fechaEntradaValida && posicion < fechaEntradaTexto.length(); posicion++) {
                                            char caracter = fechaEntradaTexto.charAt(posicion);
                                            if (posicion == 2 || posicion == 5) {
                                                fechaEntradaValida = caracter == '/';
                                            } else {
                                                fechaEntradaValida = caracter >= '0' && caracter <= '9';
                                            }
                                        }
                                        if (fechaEntradaValida) {
                                            int dia = Integer.parseInt(fechaEntradaTexto.substring(0, 2));
                                            int mes = Integer.parseInt(fechaEntradaTexto.substring(3, 5));
                                            int anio = Integer.parseInt(fechaEntradaTexto.substring(6, 10));
                                            if (anio > 0 && mes >= 1 && mes <= 12 && dia >= 1
                                                    && dia <= YearMonth.of(anio, mes).lengthOfMonth()) {
                                                fechaEntrada = LocalDate.of(anio, mes, dia);
                                            }
                                        }
                                        String nochesTexto = IO.readln("Noches: ");
                                        //comprobamos que sean dígitos
                                        int noches = 0;
                                        boolean nochesValido = nochesTexto != null && !nochesTexto.isEmpty() && nochesTexto.length() <= 9;
                                        for (int posicion = 0; nochesValido && posicion < nochesTexto.length(); posicion++) {
                                            char digito = nochesTexto.charAt(posicion);
                                            nochesValido = digito >= '0' && digito <= '9';
                                        }
                                        if (nochesValido) noches = Integer.parseInt(nochesTexto);
                                        String huespedesTexto = IO.readln("Huéspedes: ");
                                        //comprobamos que sean dígitos
                                        int huespedes = 0;
                                        boolean huespedesValido = huespedesTexto != null && !huespedesTexto.isEmpty() && huespedesTexto.length() <= 9;
                                        for (int posicion = 0; huespedesValido && posicion < huespedesTexto.length(); posicion++) {
                                            char digito = huespedesTexto.charAt(posicion);
                                            huespedesValido = digito >= '0' && digito <= '9';
                                        }
                                        if (huespedesValido) huespedes = Integer.parseInt(huespedesTexto);

                                        if (localidad == null || localidad.isEmpty() || fechaEntrada == null || noches < 1 || huespedes < 1) {
                                            IO.println("Los datos de la estancia no son válidos.");
                                        } else {
                                            //buscamos en las dos viviendas
                                            Vivienda libre1 = propietario1 == null ? null
                                                    : propietario1.disponibilidad(localidad, fechaEntrada, noches, huespedes);
                                            Vivienda libre2 = propietario2 == null ? null
                                                    : propietario2.disponibilidad(localidad, fechaEntrada, noches, huespedes);
                                            if (libre1 == null && libre2 == null) {
                                                IO.println("No hay viviendas disponibles.");
                                            } else {
                                                if (libre1 != null) IO.println(libre1);
                                                if (libre2 != null) IO.println(libre2);

                                                //reservamos por ID
                                                String idViviendaTexto = IO.readln("ID de la vivienda (0 para volver): ");
                                                //comprobamos que sean dígitos
                                                int idVivienda = 0;
                                                boolean idViviendaValido = idViviendaTexto != null && !idViviendaTexto.isEmpty() && idViviendaTexto.length() <= 9;
                                                for (int posicion = 0; idViviendaValido && posicion < idViviendaTexto.length(); posicion++) {
                                                    char digito = idViviendaTexto.charAt(posicion);
                                                    idViviendaValido = digito >= '0' && digito <= '9';
                                                }
                                                if (idViviendaValido) idVivienda = Integer.parseInt(idViviendaTexto);
                                                if (idVivienda != 0) {
                                                    Vivienda elegida = null;
                                                    if (libre1 != null && libre1.getId() == idVivienda) elegida = libre1;
                                                    if (libre2 != null && libre2.getId() == idVivienda) elegida = libre2;
                                                    if (usuarioActivo.crearReserva(elegida, fechaEntrada, noches, huespedes)) {
                                                        IO.println("Reserva creada.");
                                                    } else {
                                                        IO.println("No se pudo crear la reserva.");
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    case 2: {// 2. Ver mis reservas
                                        IO.println(usuarioActivo.verReservas());
                                        break;
                                    }
                                    case 3: {// 3. Modificar mis reservas
                                        IO.println(usuarioActivo.verReservas());
                                        //pedimos el ID que quiere cancelar
                                        String idReservaTexto = IO.readln("ID de la reserva que quieres cancelar (0 para volver): ");
                                        //comprobamos que sean dígitos
                                        int idReserva = 0;
                                        boolean idReservaValido = idReservaTexto != null && !idReservaTexto.isEmpty() && idReservaTexto.length() <= 9;
                                        for (int posicion = 0; idReservaValido && posicion < idReservaTexto.length(); posicion++) {
                                            char digito = idReservaTexto.charAt(posicion);
                                            idReservaValido = digito >= '0' && digito <= '9';
                                        }
                                        if (idReservaValido) idReserva = Integer.parseInt(idReservaTexto);
                                        if (idReserva != 0) {
                                            String respuesta = IO.readln("¿Cancelar la reserva? (S/N): ");
                                            if ("S".equalsIgnoreCase(respuesta)) {
                                                IO.println(usuarioActivo.cancelarReserva(idReserva) ? "Reserva cancelada." : "Reserva no encontrada.");
                                            }
                                        }
                                        break;
                                    }
                                    case 4: {// 4. Ver mi perfil
                                        IO.println(usuarioActivo);
                                        break;
                                    }
                                    case 5: {// 5. Modificar mi perfil
                                        //elegimos el dato
                                        String dato = IO.readln("1. Nombre | 2. Apellidos | 3. Correo | 4. Clave | 5. Móvil: ");
                                        if (dato == null || dato.length() != 1 || dato.charAt(0) < '1' || dato.charAt(0) > '5') {
                                            IO.println("Opción no válida.");
                                        } else {
                                            //pedimos el nuevo valor
                                            String valor = IO.readln("Nuevo valor: ");
                                            if (valor == null || valor.isEmpty()) {
                                                IO.println("Introduce un valor.");
                                            } else {
                                                boolean cambiado = true;
                                                switch (Integer.parseInt(dato)) {
                                                    case 1:
                                                        cambiado = usuarioActivo.cambiaNombre(valor);
                                                        break;
                                                    case 2:
                                                        usuarioActivo.setApellidos(valor);
                                                        break;
                                                    case 3:
                                                        cambiado = usuarioActivo.cambiaEmail(valor);
                                                        break;
                                                    case 4:
                                                        cambiado = usuarioActivo.cambiaClave(valor);
                                                        break;
                                                    case 5:
                                                        cambiado = usuarioActivo.cambiarMovil(valor);
                                                        break;
                                                }
                                                IO.println(cambiado ? "Dato modificado." : "No se pudo modificar el dato.");
                                            }
                                        }
                                        break;
                                    }
                                    case 6: {// 6. Cerrar sesión
                                        if (entrada != null) IO.println("Sesión cerrada.");
                                        break;
                                    }
                                    default:
                                        IO.println("Opción no válida.");
                                        break;
                                }
                                //volvemos al menú
                                if (opcionUsuario != 6) {
                                    if (IO.readln("  Pulsa para continuar... ") != null) {
                                        Utils.limpiaPantalla();
                                    } else {
                                        opcionUsuario = 6;
                                    }
                                }
                            } while (opcionUsuario != 6);
                        } else if (propietarioActivo != null) {
                            int opcionPropietario;
                            //abrimos el menú de la sesión
                            Utils.cargando();
                            Utils.limpiaPantalla();
                            do {
                                IO.println(Menus.menuPropietario());
                                String entrada = IO.readln("Introduce una opción: ");
                                opcionPropietario = 7;
                                if (entrada != null) {
                                    entrada = entrada.trim();
                                    opcionPropietario = 0;
                                    if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
                                        opcionPropietario = entrada.charAt(0) - '0';
                                    }
                                }
                                switch (opcionPropietario) {
                                    case 1: {// 1. Ver mi vivienda
                                        IO.println(propietarioActivo.verVivienda());
                                        break;
                                    }
                                    case 2: {// 2. Editar mi vivienda
                                        //creamos la vivienda si todavía no existe
                                        if (propietarioActivo.getVivienda() == null) {
                                            String nombre = IO.readln("Nombre de la vivienda: ");
                                            String localidad = IO.readln("Localidad: ");
                                            String direccion = IO.readln("Dirección: ");
                                            String maxHuespedesTexto = IO.readln("Huéspedes máximos: ");
                                            //comprobamos que sean dígitos
                                            int maxHuespedes = 0;
                                            boolean maxHuespedesValido = maxHuespedesTexto != null && !maxHuespedesTexto.isEmpty() && maxHuespedesTexto.length() <= 9;
                                            for (int posicion = 0; maxHuespedesValido && posicion < maxHuespedesTexto.length(); posicion++) {
                                                char digito = maxHuespedesTexto.charAt(posicion);
                                                maxHuespedesValido = digito >= '0' && digito <= '9';
                                            }
                                            if (maxHuespedesValido) maxHuespedes = Integer.parseInt(maxHuespedesTexto);
                                            String precioTexto = IO.readln("Precio por noche: ");
                                            //comprobamos el precio y sus decimales
                                            double precio = 0;
                                            boolean precioValido = precioTexto != null && !precioTexto.isEmpty();
                                            int separador = -1;
                                            for (int posicion = 0; precioValido && posicion < precioTexto.length(); posicion++) {
                                                char caracter = precioTexto.charAt(posicion);
                                                if (caracter == ',' || caracter == '.') {
                                                    precioValido = separador == -1 && posicion > 0;
                                                    separador = posicion;
                                                } else {
                                                    precioValido = caracter >= '0' && caracter <= '9';
                                                }
                                            }
                                            if (precioValido) {
                                                int enteros = separador == -1 ? precioTexto.length() : separador;
                                                int decimales = separador == -1 ? 0 : precioTexto.length() - separador - 1;
                                                if (enteros <= 9 && (separador == -1 || decimales >= 1 && decimales <= 2)) {
                                                    precio = Double.parseDouble(precioTexto.replace(',', '.'));
                                                }
                                            }
                                            if (nombre == null || nombre.isEmpty() || localidad == null || localidad.isEmpty()
                                                    || direccion == null || direccion.isEmpty()) {
                                                IO.println("Completa todos los datos de la vivienda.");
                                            } else {
                                                boolean creada = propietarioActivo.crearVivienda(nombre, localidad, direccion, maxHuespedes, precio);
                                                IO.println(creada ? "Vivienda creada." : "No se pudo crear la vivienda.");
                                            }
                                        } else {
                                            //elegimos el dato que vamos a cambiar
                                            String dato = IO.readln("1. Nombre | 2. Localidad | 3. Dirección | 4. Huéspedes | 5. Precio: ");
                                            boolean cambiado = false;
                                            if ("4".equals(dato)) {
                                                String maxHuespedesTexto = IO.readln("Huéspedes máximos: ");
                                                //comprobamos que sean dígitos
                                                int maxHuespedes = 0;
                                                boolean maxHuespedesValido = maxHuespedesTexto != null && !maxHuespedesTexto.isEmpty() && maxHuespedesTexto.length() <= 9;
                                                for (int posicion = 0; maxHuespedesValido && posicion < maxHuespedesTexto.length(); posicion++) {
                                                    char digito = maxHuespedesTexto.charAt(posicion);
                                                    maxHuespedesValido = digito >= '0' && digito <= '9';
                                                }
                                                if (maxHuespedesValido) maxHuespedes = Integer.parseInt(maxHuespedesTexto);
                                                cambiado = propietarioActivo.cambiarMaxHuespedesVivienda(maxHuespedes);
                                            } else if ("5".equals(dato)) {
                                                String precioTexto = IO.readln("Precio por noche: ");
                                                //comprobamos el precio y sus decimales
                                                double precio = 0;
                                                boolean precioValido = precioTexto != null && !precioTexto.isEmpty();
                                                int separador = -1;
                                                for (int posicion = 0; precioValido && posicion < precioTexto.length(); posicion++) {
                                                    char caracter = precioTexto.charAt(posicion);
                                                    if (caracter == ',' || caracter == '.') {
                                                        precioValido = separador == -1 && posicion > 0;
                                                        separador = posicion;
                                                    } else {
                                                        precioValido = caracter >= '0' && caracter <= '9';
                                                    }
                                                }
                                                if (precioValido) {
                                                    int enteros = separador == -1 ? precioTexto.length() : separador;
                                                    int decimales = separador == -1 ? 0 : precioTexto.length() - separador - 1;
                                                    if (enteros <= 9 && (separador == -1 || decimales >= 1 && decimales <= 2)) {
                                                        precio = Double.parseDouble(precioTexto.replace(',', '.'));
                                                    }
                                                }
                                                cambiado = propietarioActivo.cambiarPrecioNocheVivienda(precio);
                                            } else if (dato != null && dato.length() == 1 && dato.charAt(0) >= '1' && dato.charAt(0) <= '3') {
                                                String valor = IO.readln("Nuevo valor: ");
                                                if (valor != null && !valor.isEmpty()) {
                                                    switch (Integer.parseInt(dato)) {
                                                        case 1:
                                                            cambiado = propietarioActivo.cambiarNombreVivienda(valor);
                                                            break;
                                                        case 2:
                                                            cambiado = propietarioActivo.cambiarLocalidadVivienda(valor);
                                                            break;
                                                        case 3:
                                                            cambiado = propietarioActivo.cambiarDireccionVivienda(valor);
                                                            break;
                                                    }
                                                }
                                            }
                                            IO.println(cambiado ? "Vivienda modificada." : "No se pudo modificar la vivienda.");
                                        }
                                        break;
                                    }
                                    case 3: {// 3. Ver reservas de mi vivienda
                                        IO.println(propietarioActivo.verReservas());
                                        break;
                                    }
                                    case 4: {// 4. Bloquear fechas
                                        //pedimos las fechas del bloqueo
                                        String fechaInicioTexto = IO.readln("Fecha de inicio (dd/mm/aaaa): ");
                                        LocalDate fechaInicio = null;
                                        //comprobamos el formato de la fecha
                                        boolean fechaInicioValida = fechaInicioTexto != null && fechaInicioTexto.length() == 10;
                                        for (int posicion = 0; fechaInicioValida && posicion < fechaInicioTexto.length(); posicion++) {
                                            char caracter = fechaInicioTexto.charAt(posicion);
                                            if (posicion == 2 || posicion == 5) {
                                                fechaInicioValida = caracter == '/';
                                            } else {
                                                fechaInicioValida = caracter >= '0' && caracter <= '9';
                                            }
                                        }
                                        if (fechaInicioValida) {
                                            int dia = Integer.parseInt(fechaInicioTexto.substring(0, 2));
                                            int mes = Integer.parseInt(fechaInicioTexto.substring(3, 5));
                                            int anio = Integer.parseInt(fechaInicioTexto.substring(6, 10));
                                            if (anio > 0 && mes >= 1 && mes <= 12 && dia >= 1
                                                    && dia <= YearMonth.of(anio, mes).lengthOfMonth()) {
                                                fechaInicio = LocalDate.of(anio, mes, dia);
                                            }
                                        }
                                        String fechaFinTexto = IO.readln("Fecha de fin (dd/mm/aaaa): ");
                                        LocalDate fechaFin = null;
                                        //comprobamos el formato de la fecha
                                        boolean fechaFinValida = fechaFinTexto != null && fechaFinTexto.length() == 10;
                                        for (int posicion = 0; fechaFinValida && posicion < fechaFinTexto.length(); posicion++) {
                                            char caracter = fechaFinTexto.charAt(posicion);
                                            if (posicion == 2 || posicion == 5) {
                                                fechaFinValida = caracter == '/';
                                            } else {
                                                fechaFinValida = caracter >= '0' && caracter <= '9';
                                            }
                                        }
                                        if (fechaFinValida) {
                                            int dia = Integer.parseInt(fechaFinTexto.substring(0, 2));
                                            int mes = Integer.parseInt(fechaFinTexto.substring(3, 5));
                                            int anio = Integer.parseInt(fechaFinTexto.substring(6, 10));
                                            if (anio > 0 && mes >= 1 && mes <= 12 && dia >= 1
                                                    && dia <= YearMonth.of(anio, mes).lengthOfMonth()) {
                                                fechaFin = LocalDate.of(anio, mes, dia);
                                            }
                                        }
                                        if (fechaInicio == null || fechaFin == null || !fechaFin.isAfter(fechaInicio)) {
                                            IO.println("Introduce un periodo válido.");
                                        } else {
                                            boolean bloqueado = propietarioActivo.establecerPeriodoNoDisponible(fechaInicio, fechaFin);
                                            IO.println(bloqueado ? "Periodo bloqueado." : "No se pudo bloquear ese periodo.");
                                        }
                                        break;
                                    }
                                    case 5: {// 5. Ver mi perfil
                                        IO.println(propietarioActivo);
                                        break;
                                    }
                                    case 6: {// 6. Modificar mi perfil
                                        //elegimos el dato
                                        String dato = IO.readln("1. Nombre | 2. Apellidos | 3. Correo | 4. Clave | 5. Móvil: ");
                                        if (dato == null || dato.length() != 1 || dato.charAt(0) < '1' || dato.charAt(0) > '5') {
                                            IO.println("Opción no válida.");
                                        } else {
                                            //pedimos el nuevo valor
                                            String valor = IO.readln("Nuevo valor: ");
                                            if (valor == null || valor.isEmpty()) {
                                                IO.println("Introduce un valor.");
                                            } else {
                                                boolean cambiado = true;
                                                switch (Integer.parseInt(dato)) {
                                                    case 1:
                                                        propietarioActivo.setNombre(valor);
                                                        break;
                                                    case 2:
                                                        propietarioActivo.setApellidos(valor);
                                                        break;
                                                    case 3:
                                                        propietarioActivo.setEmail(valor);
                                                        break;
                                                    case 4:
                                                        propietarioActivo.setClave(valor);
                                                        break;
                                                    case 5:
                                                        propietarioActivo.setMovil(valor);
                                                        break;
                                                }
                                                IO.println(cambiado ? "Dato modificado." : "No se pudo modificar el dato.");
                                            }
                                        }
                                        break;
                                    }
                                    case 7: {// 7. Cerrar sesión
                                        if (entrada != null) IO.println("Sesión cerrada.");
                                        break;
                                    }
                                    default:
                                        IO.println("Opción no válida.");
                                        break;
                                }
                                //volvemos al menú
                                if (opcionPropietario != 7) {
                                    if (IO.readln("  Pulsa para continuar... ") != null) {
                                        Utils.limpiaPantalla();
                                    } else {
                                        opcionPropietario = 7;
                                    }
                                }
                            } while (opcionPropietario != 7);
                        } else if (adminActivo != null) {
                            Vivienda vivienda1 = propietario1 == null ? null : propietario1.getVivienda();
                            Vivienda vivienda2 = propietario2 == null ? null : propietario2.getVivienda();
                            int opcionAdmin;
                            //abrimos el menú de la sesión
                            Utils.cargando();
                            Utils.limpiaPantalla();
                            do {
                                IO.println(Menus.menuAdministrador());
                                String entrada = IO.readln("Introduce una opción: ");
                                opcionAdmin = 6;
                                if (entrada != null) {
                                    entrada = entrada.trim();
                                    opcionAdmin = 0;
                                    if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
                                        opcionAdmin = entrada.charAt(0) - '0';
                                    }
                                }
                                switch (opcionAdmin) {
                                    case 1: {// 1. Ver todas las viviendas
                                        IO.println(adminActivo.verTodasLasViviendas(vivienda1, vivienda2));
                                        break;
                                    }
                                    case 2: {// 2. Ver todos los usuarios
                                        IO.println(adminActivo.verTodosLosUsuarios(usuario1, usuario2));
                                        break;
                                    }
                                    case 3: {// 3. Ver todas las reservas
                                        IO.println(adminActivo.verTodasLasReservas(vivienda1, vivienda2));
                                        break;
                                    }
                                    case 4: {// 4. Ver mi perfil
                                        IO.println(adminActivo);
                                        break;
                                    }
                                    case 5: {// 5. Modificar mi perfil
                                        //elegimos el dato
                                        String dato = IO.readln("1. Nombre | 2. Apellidos | 3. Clave: ");
                                        if (dato == null || dato.length() != 1 || dato.charAt(0) < '1' || dato.charAt(0) > '3') {
                                            IO.println("Opción no válida.");
                                        } else {
                                            //pedimos el nuevo valor
                                            String valor = IO.readln("Nuevo valor: ");
                                            if (valor == null || valor.isEmpty()) {
                                                IO.println("Introduce un valor.");
                                            } else {
                                                boolean cambiado = true;
                                                switch (Integer.parseInt(dato)) {
                                                    case 1:
                                                        adminActivo.setNombre(valor);
                                                        break;
                                                    case 2:
                                                        adminActivo.setApellidos(valor);
                                                        break;
                                                    case 3:
                                                        adminActivo.setClave(valor);
                                                        break;
                                                }
                                                IO.println(cambiado ? "Dato modificado." : "No se pudo modificar el dato.");
                                            }
                                        }
                                        break;
                                    }
                                    case 6: {// 6. Cerrar sesión
                                        if (entrada != null) IO.println("Sesión cerrada.");
                                        break;
                                    }
                                    default:
                                        IO.println("Opción no válida.");
                                        break;
                                }
                                //volvemos al menú
                                if (opcionAdmin != 6) {
                                    if (IO.readln("  Pulsa para continuar... ") != null) {
                                        Utils.limpiaPantalla();
                                    } else {
                                        opcionAdmin = 6;
                                    }
                                }
                            } while (opcionAdmin != 6);
                        } else if (opcionPrincipal == 4) {
                            IO.println("No queda hueco para cargar ese perfil de prueba.");
                        } else {
                            IO.println("Credenciales incorrectas.");
                        }
                    }
                    break;
                }
                case 2: {// 2. Registrar un usuario
                    //comprobamos si queda hueco
                    if (usuario1 != null && usuario2 != null) {
                        IO.println("Ya hay dos usuarios registrados.");
                    } else {
                        //pedimos los datos
                        String email = IO.readln("Correo electrónico: ");
                        String nombre = IO.readln("Nombre: ");
                        String apellidos = IO.readln("Apellidos: ");
                        String clave = IO.readln("Clave: ");
                        String movil = IO.readln("Móvil: ");
                        if (email == null || nombre == null || apellidos == null || clave == null || movil == null
                                || email.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || clave.isEmpty() || movil.isEmpty()) {
                            IO.println("Completa todos los datos.");
                        } else {
                            //guardamos en el primer hueco libre
                            Usuario nuevo = new Usuario(email, nombre, clave, apellidos, movil);
                            if (usuario1 == null) {
                                usuario1 = nuevo;
                            } else {
                                usuario2 = nuevo;
                            }
                            IO.println("Usuario registrado correctamente.");
                        }
                    }
                    break;
                }
                case 3: {// 3. Registrar un propietario
                    //comprobamos si queda hueco
                    if (propietario1 != null && propietario2 != null) {
                        IO.println("Ya hay dos propietarios registrados.");
                    } else {
                        //pedimos los datos
                        String email = IO.readln("Correo electrónico: ");
                        String nombre = IO.readln("Nombre: ");
                        String apellidos = IO.readln("Apellidos: ");
                        String clave = IO.readln("Clave: ");
                        String movil = IO.readln("Móvil: ");
                        if (email == null || nombre == null || apellidos == null || clave == null || movil == null
                                || email.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || clave.isEmpty() || movil.isEmpty()) {
                            IO.println("Completa todos los datos.");
                        } else {
                            //guardamos en el primer hueco libre
                            Propietario nuevo = new Propietario(nombre, apellidos, email, clave, movil);
                            if (propietario1 == null) {
                                propietario1 = nuevo;
                            } else {
                                propietario2 = nuevo;
                            }
                            IO.println("Propietario registrado correctamente.");
                        }
                    }
                    break;
                }
                case 5: {// 5. Salir
                    if (entradaPrincipal != null) IO.println("Hasta pronto.");
                    break;
                }
                default:
                    IO.println("Opción no válida.");
                    break;
            }
            //volvemos al menú principal
            if (opcionPrincipal != 5) {
                if (IO.readln("  Pulsa para continuar... ") != null) {
                    Utils.limpiaPantalla();
                } else {
                    opcionPrincipal = 5;
                }
            }
        } while (opcionPrincipal != 5);
    }
}
