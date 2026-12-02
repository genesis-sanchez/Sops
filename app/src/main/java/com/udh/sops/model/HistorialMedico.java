package com.udh.sops.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistorialMedico {
    private static String dato(String texto) { return texto == null || texto.trim().isEmpty() ? "Sin registrar" : texto; }
    public static List<EntradaHistorial> cargar(SopsDatabase base, long mascotaId) {
        List<EntradaHistorial> lista = new ArrayList<>();
        base.runInTransaction(() -> {
            for (Vacuna v : base.vacunaDao().obtenerPorMascota(mascotaId)) {
                lista.add(new EntradaHistorial("vacuna", v.getId(), dato(v.getNombre()), v.getFecha(),
                        "Estado: " + (v.isAplicada() ? "aplicada" : "pendiente") + "\nDosis: " + v.getDosis()
                        + "\nPróxima fecha: " + dato(v.getProximaFecha()) + "\nVeterinario: " + dato(v.getVeterinario())
                        + "\nObservaciones: " + dato(v.getObservaciones())));
            }
            for (VisitaVeterinaria v : base.visitaVeterinariaDao().obtenerPorMascota(mascotaId)) {
                lista.add(new EntradaHistorial("visita", v.getId(), dato(v.getMotivo()), v.getFecha(),
                        "Diagnóstico: " + dato(v.getDiagnostico()) + "\nTratamiento: " + dato(v.getTratamiento())
                        + "\nVeterinario: " + dato(v.getVeterinario()) + "\nClínica: " + dato(v.getClinica())
                        + "\nPeso (kg): " + dato(v.getPeso()) + "\nPróxima revisión: " + dato(v.getProximaRevision())
                        + "\nObservaciones: " + dato(v.getObservaciones())));
            }
            for (Medicamento m : base.medicamentoDao().obtenerPorMascota(mascotaId)) {
                lista.add(new EntradaHistorial("medicamento", m.getId(), dato(m.getNombre()), m.getFechaInicio(),
                        "Dosis: " + dato(m.getDosis()) + "\nCada " + m.getIntervaloHoras() + " horas"
                        + "\nFecha de fin: " + dato(m.getFechaFin()) + "\nIndicaciones: " + dato(m.getIndicaciones())
                        + "\nEstado: " + (m.isActivo() ? "activo" : "inactivo")));
            }
        });
        Collections.sort(lista);
        return lista;
    }
}
