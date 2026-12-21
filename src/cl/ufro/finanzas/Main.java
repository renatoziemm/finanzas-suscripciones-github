package cl.ufro.finanzas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            Suscripcion s = new Suscripcion("Spotify", 4550, LocalDate.of(2027, 1, 15));
            System.out.println("Creada: " + s.getNombre() + " - $" + s.getCostoMensual()
                    + " - Proximo cobro: " + s.getFechaProximoCobro()
                    + " - Activa: " + s.isActiva());

            s.cancelar();
            System.out.println("Despues de cancelar - Activa: " + s.isActiva());
        } catch (MontoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Suscripcion invalida = new Suscripcion("Netflix", 0, LocalDate.of(2027, 1, 20));
            System.out.println("Creada: " + invalida.getNombre());
        } catch (MontoInvalidoException e) {
            System.out.println("Error capturado correctamente: " + e.getMessage());
        }
    }
}
