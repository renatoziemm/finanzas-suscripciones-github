package cl.ufro.finanzas;

import java.time.LocalDate;

public class Suscripcion {
    private String nombre;
    private double costoMensual;
    private LocalDate fechaProximoCobro;
    private boolean activa;

    public Suscripcion(String nombre, double costoMensual, LocalDate fechaProximoCobro)
            throws MontoInvalidoException {
        if (costoMensual <= 0) {
            throw new MontoInvalidoException("El costo mensual debe ser mayor a 0.");
        }
        this.nombre = nombre;
        this.costoMensual = costoMensual;
        this.fechaProximoCobro = fechaProximoCobro;
        this.activa = true;
    }

    public void cancelar() {
        this.activa = false;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCostoMensual() {
        return costoMensual;
    }

    public LocalDate getFechaProximoCobro() {
        return fechaProximoCobro;
    }

    public boolean isActiva() {
        return activa;
    }
}
