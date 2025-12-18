package com.universidad.academica;

public interface IAcademicaService {
    /**
     * Verifica si un estudiante cumple los requisitos académicos para un curso.
     * (Ej: si ya vio los prerrequisitos).
     */
    boolean validarPrerrequisitos(String idEstudiante, String idCurso);

    /**
     * Realiza la inscripción formal en el sistema académico.
     */
    void registrarInscripcion(String idEstudiante, String idCurso);
}