package modelos;

import java.time.LocalDate;

public class Propietario {
    //declaramos atributos
    private String nombre;
    private String apellidos;
    private String email;
    private String clave;
    private String movil;
    private Vivienda vivienda;

    //constructor
    public Propietario(String nombre, String apellidos, String email, String clave, String movil) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.clave = clave;
        this.movil = movil;
    }

    //getters
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEmail() {
        return email;
    }

    public String getClave() {
        return clave;
    }

    public String getMovil() {
        return movil;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setMovil(String movil) {
        this.movil = movil;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    //toString()
    public String toString() {
        return """
            ╔══════════════════════════════════════╗
            ║        DATOS DEL PROPIETARIO         ║
            ╠══════════════════════════════════════╣
            ║ Nombre:     %-24.24s ║
            ║ Apellidos:  %-24.24s ║
            ║ Email:      %-24.24s ║
            ║ Móvil:      %-24.24s ║
            ║ Vivienda:   %-24.24s ║
            ╚══════════════════════════════════════╝
            """.formatted(nombre, apellidos, email, movil, vivienda == null ? "Sin asignar" : vivienda.getNombre());
    }

    //otros métodos
    
    // crearVivienda(): crearla solo si el propietario todavía no tiene una. Una por propietario
    public boolean crearVivienda(String nombre, String localidad, String direccion, int maxHuespedes, double precioNoche){
        if (vivienda != null) return false;
        if (nombre.isEmpty() || localidad.isEmpty() || direccion.isEmpty() || maxHuespedes < 1 || precioNoche < 1) return false; //todo revisar
        vivienda = new Vivienda(nombre, localidad, direccion, maxHuespedes, precioNoche);
        return true;
    }

    // cambiarNombreVivienda()
    public boolean cambiarNombreVivienda(String nombre) {
        if (vivienda == null) return false;
        if (nombre.isEmpty()) return false; //todo revisar
        vivienda.setNombre(nombre);
        return true;
    }

    // cambiarLocalidadVivienda()
    public boolean cambiarLocalidadVivienda(String localidad){
        if (vivienda == null) return false;
        if (localidad.isEmpty()) return false;
        vivienda.setLocalidad(localidad);
        return true;
    }

    // cambiarDireccionVivienda()
    public boolean cambiarDireccionVivienda(String direccion){
        if (vivienda == null) return false;
        if (direccion.isEmpty()) return false;
        vivienda.setDireccion(direccion);
        return true;
    }

    // cambiarMaxHuespedesVivienda()
    public boolean cambiarMaxHuespedesVivienda(int maxHuespedes){
        if (vivienda == null) return false;
        if (maxHuespedes < 1) return false;
        vivienda.setMaxHuespedes(maxHuespedes);
        return true;
    }

    // cambiarPrecioNocheVivienda()
    public boolean cambiarPrecioNocheVivienda(double precioNoche){
        if (vivienda == null) return false;
        if (precioNoche < 1) return false;
        vivienda.setPrecioNoche(precioNoche);
        return true;
    }

    //busca alojamiento
    public Vivienda buscarVivienda(int id) {
        //primero comprobamos que no haya viviendas sin crear y coincida con el id introducido
        if (vivienda != null && vivienda.getId() == id) return vivienda; //devuelve la vivienda si pasan las comprobaciones
        return null; //todo tener cuidado con el null
    }

    // verVivienda(): consultar la vivienda de este propietario.
    public String verVivienda() {
        if (vivienda == null) {
            return "No tienes una vivienda registrada";
        }
        return vivienda.toString();
    }

    // verReservas(): consultar las reservas de su vivienda.
    public String verReservas(){
        if (vivienda == null) {
            return "No tienes una vivienda registrada";
        }

        Reserva reserva1 = vivienda.getReserva1();
        Reserva reserva2 = vivienda.getReserva2();

        if (reserva1 == null && reserva2 == null) {
            return "Tu vivienda no tiene reservas";
        }

        String texto = "";
        if (reserva1 != null) {
            texto += reserva1.toString();
        }
        if (reserva2 != null) {
            texto += reserva2.toString();
        }
        return texto;
    }

    // establecerPeriodoNoDisponible(): bloquear las fechas para que no se puedan reservar.
    public boolean establecerPeriodoNoDisponible(LocalDate fechaInicio, LocalDate fechaFin){
        //primero comprobamos que vivienda no sea null
        if (vivienda == null) return false;
        //comprobamos que fecha inicio y fecha fin introducidas no sean null
        if (fechaInicio == null || fechaFin == null) return false;
        //comprobamos que el fin sea posterior al inicio
        if (!fechaFin.isAfter(fechaInicio)) return false;
        //comprobamos que la primera reserva existe
        Reserva reserva1 = vivienda.getReserva1();
        if (reserva1 != null) {
            //comprobamos que las fechas no estén a null
            LocalDate otraEntrada = reserva1.getFechaInicio();
            LocalDate otraSalida = reserva1.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;
            //comprobamos si el periodo se solapa con la primera reserva
            boolean seSolapan = !fechaInicio.isAfter(otraSalida) && !fechaFin.isBefore(otraEntrada);
            if (seSolapan) return false;
        }
        //comprobamos que la segunda reserva existe
        Reserva reserva2 = vivienda.getReserva2();
        if (reserva2 != null) {
            //comprobamos que las fechas no estén a null
            LocalDate otraEntrada = reserva2.getFechaInicio();
            LocalDate otraSalida = reserva2.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;
            //comprobamos si el periodo se solapa con la segunda reserva
            boolean seSolapan = !fechaInicio.isAfter(otraSalida) && !fechaFin.isBefore(otraEntrada);
            if (seSolapan) return false;
        }

        //guardamos el bloqueo en un hueco libre, sin sustituir una reserva
        if (reserva1 != null && reserva2 != null) return false;
        long noches = java.time.temporal.ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        long maximoNoches = Integer.MAX_VALUE;
        if (noches > maximoNoches) return false;
        Reserva bloqueo = new Reserva(fechaInicio, fechaFin, (int) noches, 0, true, 0, 0);
        bloqueo.setVivienda(vivienda);
        if (reserva1 == null) {
            vivienda.setReserva1(bloqueo);
        } else {
            vivienda.setReserva2(bloqueo);
        }
        return true;
    }
    // disponibilidad()
    public Vivienda disponibilidad(String localidad, LocalDate fechaEntrada, int noches, int huespedes){
        //comprobamos que el propietario tenga vivienda
        if (vivienda == null) return null;
        //comprobamos que la localidad introducida coincida
        if (localidad == null || localidad.isEmpty()) return null;
        if (!localidad.trim().equalsIgnoreCase(vivienda.getLocalidad())) return null;
        //comprobamos los huéspedes, la fecha de entrada y las noches
        if (huespedes < 1 || huespedes > vivienda.getMaxHuespedes()) return null;
        if (fechaEntrada == null || noches < 1) return null;

        //calculamos la fecha de salida con las noches solicitadas
        LocalDate fechaSalida = fechaEntrada.plusDays(noches);
        if (!comprobarDisponibilidad(fechaEntrada, fechaSalida)) return null;

        //si las fechas están libres, devolvemos la vivienda
        return vivienda;
    }

    // noDisponibilidad(): nombres del UML; revisar qué necesita cada uno
    public Vivienda noDisponibilidad(String localidad, LocalDate fechaEntrada, int noches, int huespedes){
        //comprobamos que el propietario tenga vivienda
        if (vivienda == null) return null;
        //comprobamos que la localidad introducida coincida
        if (localidad == null || localidad.isEmpty()) return null;
        if (!localidad.trim().equalsIgnoreCase(vivienda.getLocalidad())) return null;
        //comprobamos los huéspedes, la fecha de entrada y las noches
        if (huespedes < 1 || huespedes > vivienda.getMaxHuespedes()) return null;
        if (fechaEntrada == null || noches < 1) return null;

        //si la vivienda está libre, no la mostramos como no disponible
        if (disponibilidad(localidad, fechaEntrada, noches, huespedes) != null) return null;

        //la vivienda coincide con la búsqueda pero no está libre
        return vivienda;
    }

    //comprobarDisponibilidad(): comprobar si las fechas de la vivienda están libres
    public boolean comprobarDisponibilidad(LocalDate fechaEntrada, LocalDate fechaSalida){
        //comprobamos que exista la vivienda
        if (vivienda == null) return false;
        //comprobamos que las fechas no sean null y que la salida sea posterior
        if (fechaEntrada == null || fechaSalida == null) return false;
        if (!fechaSalida.isAfter(fechaEntrada)) return false;

        Reserva reserva1 = vivienda.getReserva1();
        Reserva reserva2 = vivienda.getReserva2();

        //comprobamos la primera reserva solo si existe
        if (reserva1 != null) {
            LocalDate otraEntrada = reserva1.getFechaInicio();
            LocalDate otraSalida = reserva1.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;
            boolean seSolapan = !fechaEntrada.isAfter(otraSalida) && !fechaSalida.isBefore(otraEntrada);
            if (seSolapan) return false;
        }

        //comprobamos la segunda reserva solo si existe
        if (reserva2 != null) {
            LocalDate otraEntrada = reserva2.getFechaInicio();
            LocalDate otraSalida = reserva2.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;
            boolean seSolapan = !fechaEntrada.isAfter(otraSalida) && !fechaSalida.isBefore(otraEntrada);
            if (seSolapan) return false;
        }

        //si no hay solapamientos, las fechas están libres
        return true;
    }


}
