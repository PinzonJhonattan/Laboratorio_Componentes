package com.universidad.procesos;

import com.universidad.academica.IAcademicaService;
import com.universidad.financiera.IFinancieraService;
import com.universidad.recursos.IRecursosService;
import com.universidad.estudiantil.IEstudiantilService;
// Talento Humano no se usa en matrícula de estudiante, sino en programación académica.

public class GestorMatriculas {

    // Dependencias (Solo Interfaces)
    private final IAcademicaService academica;
    private final IFinancieraService financiera;
    private final IRecursosService recursos;
    private final IEstudiantilService estudiantil;

    // Constructor: ¡Dame las implementaciones que quieras, yo solo necesito que cumplan el contrato!
    public GestorMatriculas(IAcademicaService a, IFinancieraService f, IRecursosService r, IEstudiantilService e) {
        this.academica = a;
        this.financiera = f;
        this.recursos = r;
        this.estudiantil = e;
    }

    /**
     * El flujo principal del negocio que coordina todo.
     */
    public void procesarMatricula(String idEstudiante, String idCurso) {
        System.out.println("===== INICIANDO PROCESO DE MATRÍCULA PARA: " + idEstudiante + " =====");

        // 1. Validaciones de Paz y Salvo (Financiero, Recursos, Disciplinario)
        boolean pazYSalvoFin = financiera.verificarPazYSalvoFinanciero(idEstudiante);
        boolean pazYSalvoRec = recursos.verificarPazYSalvoRecursos(idEstudiante);
        boolean estadoDisciplinario = estudiantil.verificarEstadoDisciplinario(idEstudiante);

        if (pazYSalvoFin && pazYSalvoRec && estadoDisciplinario) {
            System.out.println("> [OK] El estudiante no tiene bloqueos administrativos.");

            // 2. Validación Académica
            if (academica.validarPrerrequisitos(idEstudiante, idCurso)) {
                System.out.println("> [OK] Prerrequisitos académicos cumplidos.");

                // 3. Ejecución: Se cobra y se inscribe
                financiera.generarOrdenDePago(idEstudiante, 1200.00, "Matrícula Curso " + idCurso);
                academica.registrarInscripcion(idEstudiante, idCurso);

                System.out.println("===== ¡MATRÍCULA EXITOSA! =====");
            } else {
                System.out.println("===== ERROR: No cumple los prerrequisitos académicos. =====");
            }
        } else {
            System.out.println("===== ERROR: El estudiante tiene bloqueos por deudas o sanciones. =====");
        }
    }
}