package com.universidad.estudiantil;

public interface IEstudiantilService {
    /**
     * Verifica si el estudiante no tiene sanciones disciplinarias vigentes que le impidan matricularse.
     */
    boolean verificarEstadoDisciplinario(String idEstudiante);
}