package com.universidad.recursos;

public interface IRecursosService {
    /**
     * Verifica si el estudiante no debe libros ni ha dañado equipos de laboratorio.
     */
    boolean verificarPazYSalvoRecursos(String idEstudiante);
}