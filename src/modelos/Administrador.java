package modelos;

public class Administrador {
    //declaramos atributos
    private String nombre;
    private String apellidos;
    private String clave;

    //constructor
    public Administrador(String nombre, String apellidos, String clave) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.clave = clave;
    }

    //getters
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getClave() {
        return clave;
    }

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }


    //toString()
    public String toString() {
        return """
            ╔══════════════════════════════════════╗
            ║       DATOS DEL ADMINISTRADOR        ║
            ╠══════════════════════════════════════╣
            ║ Nombre:     %-24.24s ║
            ║ Apellidos:  %-24.24s ║
            ╚══════════════════════════════════════╝
            """.formatted(nombre, apellidos);
    }
    

    //otros métodos
    // validarCredenciales(): comprobar el inicio de sesión.
    public boolean validarCredenciales(String nombre, String clave){
        //primero comprobamos que no están vacíos
        if (nombre.isEmpty() || clave.isEmpty()) return false;
        //comprobamos que coincidan
        return nombre.equals(this.nombre) && clave.equals(this.clave);
    }

    // verTodasLasViviendas(): consultar las viviendas que existan.
    public String verTodasLasViviendas (Vivienda vivienda1, Vivienda vivienda2){
        String viviendaAux = "";
        if (vivienda1 != null) {
            viviendaAux += vivienda1.toString();
        }
        if (vivienda2 != null) {
            viviendaAux += vivienda2.toString();
        }

        if (viviendaAux.isEmpty()) {
            return "No hay viviendas registradas";
        }
        return viviendaAux;
    }

    // verTodosLosUsuarios(): consultar los usuarios que existan.
    public String verTodosLosUsuarios(Usuario usuario1, Usuario usuario2){
        String texto = "";
        if (usuario1 != null) {
            texto += usuario1.toString();
        }
        if (usuario2 != null) {
            texto += usuario2.toString();
        }

        if (texto.isEmpty()) {
            return "No hay usuarios registrados";
        }
        return texto;
    }
    // verTodasLasReservas(): consultar las reservas, sin mostrarlas dos veces.
    public String verTodasLasReservas(Vivienda vivienda1, Vivienda vivienda2){
        String texto = "";

        if (vivienda1 != null) {
            if (vivienda1.getReserva1() != null) {
                texto += vivienda1.getReserva1().toString();
            }
            if (vivienda1.getReserva2() != null) {
                texto += vivienda1.getReserva2().toString();
            }
        }

        if (vivienda2 != null && vivienda2 != vivienda1) {
            if (vivienda2.getReserva1() != null) {
                texto += vivienda2.getReserva1().toString();
            }
            if (vivienda2.getReserva2() != null) {
                texto += vivienda2.getReserva2().toString();
            }
        }

        if (texto.isEmpty()) {
            return "No hay reservas registradas";
        }
        return texto;
    }

}
