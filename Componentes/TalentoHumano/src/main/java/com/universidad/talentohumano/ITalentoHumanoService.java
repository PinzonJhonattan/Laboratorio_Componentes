package com.universidad.talentohumano;

public interface ITalentoHumanoService {
    /**
     * Verifica si un docente tiene disponibilidad horaria y contrato activo para dictar un curso.
     */
    boolean verificarDisponibilidadDocente(String idDocente);

    /**
     * Asigna la carga académica al contrato del docente.
     */
    void asignarCargaAlDocente(String idDocente, String idCurso);
}