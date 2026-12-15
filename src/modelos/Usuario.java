package modelos;

import java.time.LocalDate;

public class Usuario {
    //declaramos atributos
    private String email;
    private String nombre;
    private String clave;
    private String apellidos;
    private String movil;
    private Reserva reserva1;
    private Reserva reserva2;

    //constructor
    public Usuario(String email, String nombre, String clave, String apellidos, String movil) {
        this.email = email;
        this.nombre = nombre;
        this.clave = clave;
        this.apellidos = apellidos;
        this.movil = movil;
    }

    //getters
    public String getNombre() {
        return nombre;
    }

    public String getClave() {
        return clave;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getMovil(){
        return movil;
    }

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setMovil(String movil){
        this.movil = movil;
    }

    //ToString()
    public String toString() {
        return """
            ╔══════════════════════════════════════╗
            ║          DATOS DEL USUARIO           ║
            ╠══════════════════════════════════════╣
            ║ Nombre:     %-24.24s ║
            ║ Apellidos:  %-24.24s ║
            ║ Email:      %-24.24s ║
            ║ Móvil:      %-24.24s ║
            ║ Reserva 1:  %-24.24s ║
            ║ Reserva 2:  %-24.24s ║
            ╚══════════════════════════════════════╝
            """.formatted(nombre, apellidos, email, movil,
                reserva1 == null ? "Sin reserva" : "Reservada",
                reserva2 == null ? "Sin reserva" : "Reservada");
    }

    //otros métodos

    //modificar perfil (móvil)
    public boolean cambiarMovil(String movil) {
        //cambiar móvil
        if (movil.length() == 6) {
            for (int i = 0; i < movil.length() ; i++) {
                if (!Character.isDigit(movil.charAt(i))) return false;
            }
            this.movil = movil;
            return true;
        }
        return false;
    }

    //cambiar clave
    public boolean cambiaClave(String clave){
        if (clave.length() >= 8 && clave.length() <= 10) {
            this.clave = clave;
            return true;
        }
        return false;
    }

    //cambiar nombre
    public boolean cambiaNombre (String nombre){
        if (nombre.isEmpty()) return false;
        for (int i = 0; i < nombre.length() ; i++) {
            if (Character.isDigit(nombre.charAt(i))) return false;
        }
        this.nombre = nombre;
        return true;
    }

    //cambiar email
    public boolean cambiaEmail(String email){
        if (!email.contains("@")) return false;
        this.email = email;
        return true;
    }

    // ver reservas: String verReservas()
    public String verReservas(){

        if (reserva1 != null && reserva2 != null) {
            return reserva1.toString() + reserva2.toString();
        }

        if (reserva1 == null && reserva2 == null) {
            return "No tienes reservas";
        }

        if (reserva1 != null && reserva2 == null){
            return reserva1.toString();
        }
            return reserva2.toString();
    }

    // crear reserva: boolean crearReserva(Vivienda vivienda, LocalDate fechaEntrada, int noches, int huespedes)
    public boolean crearReserva(Vivienda vivienda, LocalDate fechaInicio, int noches, int huespedes) {
        //primero comprobamos que al usuario le quede algún hueco libre
        if (reserva1 != null && reserva2 != null) return false;

        //comprobamos que exista la vivienda y que la fecha y las noches sean válidas
        if (vivienda == null || fechaInicio == null || noches < 1) return false;

        //comprobamos que no se supere el máximo de huéspedes
        if (huespedes < 1 || huespedes > vivienda.getMaxHuespedes()) return false;

        //calculamos la fecha de salida y el precio total de la estancia
        LocalDate fechaFin = fechaInicio.plusDays(noches);
        double precioNoche = vivienda.getPrecioNoche();
        double precioTotal = precioNoche * noches;

        //creamos la reserva del usuario, no un bloqueo del propietario
        Reserva reserva = new Reserva(fechaInicio, fechaFin, noches, huespedes, false, precioNoche, precioTotal);
        reserva.setUsuario(this);

        //aniadirReserva comprueba los huecos y las fechas de la vivienda
        if (!vivienda.aniadirReserva(reserva)) return false;

        //si la vivienda ha guardado la reserva, guardamos el mismo objeto en el usuario
        if (reserva1 == null) {
            reserva1 = reserva;
        } else {
            reserva2 = reserva;
        }

        return true;
    }

    // cancelar reserva: boolean cancelarReserva(int id)
    public boolean cancelarReserva(int id){
        //buscamos la reserva del usuario que coincide con el id
        Reserva reserva;
        if (reserva1 != null && reserva1.getId() == id) {
            reserva = reserva1;
        } else if (reserva2 != null && reserva2.getId() == id) {
            reserva = reserva2;
        } else {
            return false;
        }

        //comprobamos que en la vivienda esté guardada la misma reserva
        Vivienda vivienda = reserva.getVivienda();
        if (vivienda == null) return false;
        if (vivienda.getReserva1() != reserva && vivienda.getReserva2() != reserva) return false;

        //primero liberamos el hueco de la vivienda
        if (!vivienda.quitarReserva(id)) return false;

        //si hemos quitado la reserva de la vivienda, liberamos el hueco del usuario
        if (reserva == reserva1) {
            reserva1 = null;
        } else {
            reserva2 = null;
        }
        return true;
    }

    //validar credenciales
    public boolean validarCredenciales (String email, String clave){
        //comprobamos que no estén vacíos los campos
        if (email.isEmpty() && clave.isEmpty()) return false;//da false si están vacíos los campos
        //comprobamos que email y clave introducida coincidan con las del usuario
        return email.equals(this.email) && clave.equals(this.clave); //da false si no coincide da true si coincide
    }
    
}
