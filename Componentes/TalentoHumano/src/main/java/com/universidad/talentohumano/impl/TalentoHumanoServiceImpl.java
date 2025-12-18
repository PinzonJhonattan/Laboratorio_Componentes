package com.universidad.talentohumano.impl;
import com.universidad.talentohumano.ITalentoHumanoService;

public class TalentoHumanoServiceImpl implements ITalentoHumanoService {
    @Override
    public boolean verificarDisponibilidadDocente(String idDocente) {
        System.out.println("[RRHH] Revisando contrato y horario del docente " + idDocente + "...");
        return true; // Disponible
    }

    @Override
    public void asignarCargaAlDocente(String idDocente, String idCurso) {
        System.out.println("[RRHH] Carga académica del curso " + idCurso + " asignada al docente " + idDocente);
    }
}