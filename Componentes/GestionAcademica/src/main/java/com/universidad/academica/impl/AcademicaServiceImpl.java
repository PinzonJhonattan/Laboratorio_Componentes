package com.universidad.academica.impl;
import com.universidad.academica.IAcademicaService;

public class AcademicaServiceImpl implements IAcademicaService {
    @Override
    public boolean validarPrerrequisitos(String idEstudiante, String idCurso) {
        // Simulamos que buscamos en la historia académica del estudiante
        System.out.println("[ACADÉMICA] Verificando prerrequisitos para " + idEstudiante + " en curso " + idCurso + "...");
        return true; // Supongamos que cumple
    }

    @Override
    public void registrarInscripcion(String idEstudiante, String idCurso) {
        System.out.println("[ACADÉMICA] ¡Inscripción guardada en el sistema de registros!");
    }
}