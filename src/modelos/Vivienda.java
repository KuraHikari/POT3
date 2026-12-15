package modelos;

import java.time.LocalDate;

public class Vivienda {
    //declaramos atributos
    private int id;
    private String nombre;
    private String localidad;
    private String direccion;
    private int maxHuespedes;
    private double precioNoche;
    private Reserva reserva1;
    private Reserva reserva2;

    //atributo estático
    private static int contadorID;

    //constructor
    public Vivienda(String nombre, String localidad, String direccion, int maxHuespedes, double precioNoche) {
        contadorID ++;
        id = contadorID;
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.maxHuespedes = maxHuespedes;
        this.precioNoche = precioNoche;
    }

    //getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public int getMaxHuespedes() {
        return maxHuespedes;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public Reserva getReserva1() {
        return reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setMaxHuespedes(int maxHuespedes) {
        this.maxHuespedes = maxHuespedes;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }

    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    //toString()
    public String toString() {
        return """
            ╔══════════════════════════════════════╗
            ║         DATOS DE LA VIVIENDA         ║
            ╠══════════════════════════════════════╣
            ║ ID:               %-18.18s ║
            ║ Nombre:           %-18.18s ║
            ║ Localidad:        %-18.18s ║
            ║ Dirección:        %-18.18s ║
            ║ Huéspedes máx.:   %-18.18s ║
            ║ Precio por noche: %-18.18s ║
            ╚══════════════════════════════════════╝
            """.formatted(id, nombre, localidad, direccion, maxHuespedes, String.format(java.util.Locale.forLanguageTag("es-ES"), "%.2f €", precioNoche));
    }

    //otros métodos

    // verReservas(): mostrar las reservas que existan.
    public String verReservas(){
        //creamos el texto donde vamos a guardar las reservas
        String texto = "";

        //comprobamos que exista la primera reserva y que no sea un bloqueo
        if (reserva1 != null && !reserva1.isEsPropietario()) {
            texto += reserva1.toString();
        }

        //comprobamos lo mismo para la segunda reserva
        if (reserva2 != null && !reserva2.isEsPropietario()) {
            texto += reserva2.toString();
        }

        //si no hemos añadido ninguna reserva, devolvemos un aviso
        if (texto.isEmpty()) return "Esta vivienda no tiene reservas";
        return texto;
    }
    
    // comprobarDisponibilidad(): comprobar si las fechas están libres.
    public boolean comprobarDisponibilidad(LocalDate fechaEntrada, LocalDate fechaSalida){
        //comprobamos que las fechas no sean null
        if (fechaEntrada == null || fechaSalida == null) return false;

        //comprobamos que la salida sea posterior a la entrada
        if (!fechaSalida.isAfter(fechaEntrada)) return false;

        //comprobamos si las fechas se solapan con la primera reserva o bloqueo
        if (reserva1 != null) {
            LocalDate otraEntrada = reserva1.getFechaInicio();
            LocalDate otraSalida = reserva1.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;

            boolean seSolapan = !fechaEntrada.isAfter(otraSalida) && !fechaSalida.isBefore(otraEntrada);
            if (seSolapan) return false;
        }

        //comprobamos lo mismo para la segunda reserva o bloqueo
        if (reserva2 != null) {
            LocalDate otraEntrada = reserva2.getFechaInicio();
            LocalDate otraSalida = reserva2.getFechaFin();
            if (otraEntrada == null || otraSalida == null) return false;

            boolean seSolapan = !fechaEntrada.isAfter(otraSalida) && !fechaSalida.isBefore(otraEntrada);
            return !seSolapan;
        }

        //si las fechas no se solapan, la vivienda está libre
        return true;
    }

    // aniadirReserva(Reserva reserva): guardar la misma reserva que se crea en Usuario.
    public boolean aniadirReserva(Reserva reserva){
        //comprobamos que exista la reserva y que no pertenezca a otra vivienda
        if (reserva == null) return false;
        if (reserva.getVivienda() != null && reserva.getVivienda() != this) return false;

        //comprobamos que quede algún hueco y que las fechas estén libres
        if (reserva1 != null && reserva2 != null) return false;
        if (!comprobarDisponibilidad(reserva.getFechaInicio(), reserva.getFechaFin())) return false;

        //guardamos la reserva en el primer hueco libre
        if (reserva1 == null) {
            reserva1 = reserva;
        } else {
            reserva2 = reserva;
        }

        //asociamos la reserva a esta vivienda
        reserva.setVivienda(this);
        return true;
    }

    // quitarReserva(int id): liberar el hueco de la reserva que coincide con el id.
    public boolean quitarReserva(int id){
        //comprobamos que la reserva tenga un id asignado
        if (id <= 0) return false;

        //buscamos el id en las dos reservas sin tocar los huecos vacíos
        boolean coincideReserva1 = reserva1 != null && reserva1.getId() == id;
        boolean coincideReserva2 = reserva2 != null && reserva2.getId() == id;

        //si las dos tienen el mismo id, no sabemos cuál hay que quitar
        if (coincideReserva1 && coincideReserva2) return false;

        //liberamos solo el hueco de la reserva encontrada
        if (coincideReserva1) {
            reserva1 = null;
            return true;
        }

        if (coincideReserva2) {
            reserva2 = null;
            return true;
        }

        //el id no corresponde a ninguna reserva de esta vivienda
        return false;
    }

}
