package com.universidad.recursos.impl;

import com.universidad.recursos.IRecursosService;

public class RecursosServiceImpl implements IRecursosService {
    @Override
    public boolean verificarPazYSalvoRecursos(String idEstudiante) {
        System.out.println("[RECURSOS] Consultando Biblioteca y Laboratorios para " + idEstudiante + "...");
        // Simulamos que NO debe nada
        return true;
    }
}