package modelos;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Reserva {
    //atributos
    private int id;
    private Usuario usuario;
    private Vivienda vivienda;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int noches;
    private int huespedes;
    private boolean esPropietario;
    private double precioNoche;
    private double precioTotal;

    //atributo estático
    private static int contadorID;

    //constructor
    public Reserva(LocalDate fechaInicio, LocalDate fechaFin, int noches, int huespedes, boolean esPropietario, double precioNoche, double precioTotal) {
        //asignamos un id distinto a cada reserva
        contadorID++;
        id = contadorID;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.noches = noches;
        this.huespedes = huespedes;
        this.esPropietario = esPropietario;
        this.precioNoche = precioNoche;
        this.precioTotal = precioTotal;
    }


    //getter
    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public int getNoches() {
        return noches;
    }

    public int getHuespedes() {
        return huespedes;
    }

    public boolean isEsPropietario() {
        return esPropietario;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }


    //setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void setNoches(int noches) {
        this.noches = noches;
    }

    public void setHuespedes(int huespedes) {
        this.huespedes = huespedes;
    }

    public void setEsPropietario(boolean esPropietario) {
        this.esPropietario = esPropietario;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    //toString()
    public String toString() {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String nombreUsuario = usuario == null ? "Sin asignar"
                : usuario.getNombre() + " " + usuario.getApellidos();
        String nombreVivienda = vivienda == null ? "Sin asignar" : vivienda.getNombre();
        String idVivienda = vivienda == null ? "Sin asignar" : String.valueOf(vivienda.getId());
        String entrada = fechaInicio == null ? "Sin asignar" : fechaInicio.format(formatoFecha);
        String salida = fechaFin == null ? "Sin asignar" : fechaFin.format(formatoFecha);
        String precioPorNoche = String.format(Locale.forLanguageTag("es-ES"), "%.2f €", precioNoche);
        String total = String.format(Locale.forLanguageTag("es-ES"), "%.2f €", precioTotal);

        return """
            ╔════════════════════════════════════════════════════════════╗
            ║                    DATOS DE LA RESERVA                     ║
            ╠════════════════════════════════════════════════════════════╣
            ║ ID reserva:       %-40.40s ║
            ║ Usuario:          %-40.40s ║
            ║ Vivienda:         %-40.40s ║
            ║ ID vivienda:      %-40.40s ║
            ║ Entrada:          %-40.40s ║
            ║ Salida:           %-40.40s ║
            ║ Noches:           %-40.40s ║
            ║ Huéspedes:        %-40.40s ║
            ║ Precio por noche: %-40.40s ║
            ║ Precio total:     %-40.40s ║
            ╚════════════════════════════════════════════════════════════╝
            """.formatted(id, nombreUsuario, nombreVivienda, idVivienda,
                entrada, salida, noches, huespedes, precioPorNoche, total);
    }

    //otros métodos
    // cancelarReserva(): pedir al usuario que cancele esta reserva.
    public boolean cancelarReserva(){
        //comprobamos que sea una reserva de un usuario y no un bloqueo
        if (usuario == null || isEsPropietario()) return false;

        //el usuario libera el hueco de la vivienda y el suyo
        return usuario.cancelarReserva(id);
    }
}
