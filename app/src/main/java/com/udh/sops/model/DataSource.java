package com.udh.sops.model;

import java.util.ArrayList;
import java.util.List;

public class DataSource {
    public static Alimentacion getAlimentacionEjemplo(Mascota mascota) {
        if ("Perro".equals(mascota.getTipo())) {
            return new Alimentacion("Alimento seco para perros", "1 porción por comida",
                    "08:00 y 18:00", "Come en su plato del patio.");
        }
        if ("Gato".equals(mascota.getTipo())) {
            return new Alimentacion("Alimento seco para gatos", "1 porción por comida",
                    "08:00, 14:00 y 20:00", "Prefiere comer en un lugar tranquilo.");
        }
        return null;
    }

    public static List<RegistroMedico> getHistorialEjemplo(Mascota mascota) {
        List<RegistroMedico> lista = new ArrayList<>();
        lista.add(new RegistroMedico("12/11/2026", "Control de tratamiento",
                "Veterinaria Patitas", "Seguimiento de " + mascota.getNombre()
                + ". Se revisó su evolución y se agendó el siguiente control."));
        lista.add(new RegistroMedico("05/11/2026", "Visita veterinaria",
                "Veterinaria Patitas", "Revisión general de " + mascota.getNombre()
                + " y control de peso."));
        return lista;
    }

    public static List<Vacuna> getVacunasEjemplo(Mascota mascota) {
        List<Vacuna> lista = new ArrayList<>();
        if ("Perro".equals(mascota.getTipo())) {
            lista.add(new Vacuna("Polivalente canina", 1, "10/06/2026", "10/06/2027", true));
            lista.add(new Vacuna("Antirrábica", 1, "20/07/2026", "20/07/2027", true));
            lista.add(new Vacuna("Refuerzo de ejemplo", 2, "20/12/2026", "20/12/2027", false));
        } else if ("Gato".equals(mascota.getTipo())) {
            lista.add(new Vacuna("Triple felina", 1, "12/05/2026", "12/05/2027", true));
            lista.add(new Vacuna("Antirrábica", 1, "18/08/2026", "18/08/2027", true));
            lista.add(new Vacuna("Refuerzo de ejemplo", 2, "18/12/2026", "18/12/2027", false));
        }
        return lista;
    }

    public static List<Mascota> getMascotasEjemplo() {
        List<Mascota> lista = new ArrayList<>();
        lista.add(new Mascota("Firulais", "Perro", "Golden Retriever", "3 años", "Macho", true));
        lista.add(new Mascota("Michi", "Gato", "Siamés", "2 años", "Hembra", true));
        lista.add(new Mascota("Bobby", "Perro", "Pastor Alemán", "5 años", "Macho", false));
        lista.add(new Mascota("Luna", "Gato", "Angora", "1 año", "Hembra", false));
        lista.add(new Mascota("Rocky", "Perro", "Bulldog", "4 años", "Macho", true));
        return lista;
    }
}
