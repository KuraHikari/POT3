package utils;

public class Menus {

    // Menú principal. Devuelve el texto; Main se encarga de mostrarlo.
    public static String menuPrincipal() {
        return """
            ╔══════════════════════════════════════════════════════════════╗
            ║                        MENÚ PRINCIPAL                        ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  1. Iniciar sesión                                           ║
            ║  2. Registrar un usuario                                     ║
            ║  3. Registrar un propietario                                 ║
            ║  4. Cargar datos de prueba                                   ║
            ║  5. Salir                                                    ║
            ╚══════════════════════════════════════════════════════════════╝
            ➤ Selecciona una opción:\s
            """;
    }

    //menú de perfiles de prueba
    public static String menuPrueba() {
        return """
            ╔══════════════════════════════════════════════════════════════╗
            ║                       DATOS DE PRUEBA                        ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  1. Entrar como usuario                                      ║
            ║  2. Entrar como propietario                                  ║
            ║  3. Entrar como administrador                                ║
            ║  V. Volver                                                   ║
            ╚══════════════════════════════════════════════════════════════╝
            """;
    }

    // Menú de usuario. Devuelve el texto; Main se encarga de mostrarlo.
    public static String menuUsuario() {
        return """
            ╔══════════════════════════════════════════════════════════════╗
            ║                       MENÚ DE USUARIO                        ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  Busca un alojamiento para tus próximas vacaciones.          ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  1. Búsqueda de alojamientos                                 ║
            ║  2. Ver mis reservas                                         ║
            ║  3. Modificar mis reservas                                   ║
            ║  4. Ver mi perfil                                            ║
            ║  5. Modificar mi perfil                                      ║
            ║  6. Cerrar sesión                                            ║
            ╚══════════════════════════════════════════════════════════════╝
            ➤ Selecciona una opción:\s
            """;
    }

    // Menú de propietario. Devuelve el texto; Main se encarga de mostrarlo.
    public static String menuPropietario() {
        return """
            ╔══════════════════════════════════════════════════════════════╗
            ║                     MENÚ DE PROPIETARIO                      ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  Gestiona tus viviendas en alquiler.                         ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  1. Ver mis viviendas en alquiler                            ║
            ║  2. Editar mis viviendas                                     ║
            ║  3. Ver las reservas de mis viviendas                        ║
            ║  4. Establecer un periodo de no disponible para una vivienda ║
            ║  5. Ver mi perfil                                            ║
            ║  6. Modificar mi perfil                                      ║
            ║  7. Cerrar sesión                                            ║
            ╚══════════════════════════════════════════════════════════════╝
            ➤ Selecciona una opción:\s
            """;
    }

    // Menú de administrador. Devuelve el texto; Main se encarga de mostrarlo.
    public static String menuAdministrador() {
        return """
            ╔══════════════════════════════════════════════════════════════╗
            ║                    MENÚ DE ADMINISTRADOR                     ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  Perfil de administración.                                   ║
            ╠══════════════════════════════════════════════════════════════╣
            ║  1. Ver todas las viviendas en alquiler                      ║
            ║  2. Ver todos los usuarios del sistema                       ║
            ║  3. Ver todas las reservas de viviendas                      ║
            ║  4. Ver mi perfil                                            ║
            ║  5. Modificar mi perfil                                      ║
            ║  6. Cerrar sesión                                            ║
            ╚══════════════════════════════════════════════════════════════╝
            ➤ Selecciona una opción:\s
            """;
    }
}
