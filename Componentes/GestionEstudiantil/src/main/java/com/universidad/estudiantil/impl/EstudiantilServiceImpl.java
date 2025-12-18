package com.universidad.estudiantil.impl;
import com.universidad.estudiantil.IEstudiantilService;

public class EstudiantilServiceImpl implements IEstudiantilService {
    @Override
    public boolean verificarEstadoDisciplinario(String idEstudiante) {
        System.out.println("[ESTUDIANTIL] Revisando antecedentes disciplinarios de " + idEstudiante + "...");
        return true; // Sin sanciones
    }
}