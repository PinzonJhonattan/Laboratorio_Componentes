package com.universidad.main;

// Importamos las interfaces y las implementaciones concretas (solo aquí se conocen ambas)
import com.universidad.academica.impl.AcademicaServiceImpl;
import com.universidad.financiera.impl.FinancieraServiceImpl;
import com.universidad.recursos.impl.RecursosServiceImpl;
import com.universidad.estudiantil.impl.EstudiantilServiceImpl;
import com.universidad.talentohumano.impl.TalentoHumanoServiceImpl;
import com.universidad.procesos.GestorMatriculas;

public class Main {
    public static void main(String[] args) {
        System.out.println("Arrancando Sistema de Gestión Universitaria...");

        // 1. Instanciar los servicios concretos (los "drivers" de cada área)
        var servicioAcademico = new AcademicaServiceImpl();
        var servicioFinanciero = new FinancieraServiceImpl();
        var servicioRecursos = new RecursosServiceImpl();
        var servicioEstudiantil = new EstudiantilServiceImpl();
        var servicioRRHH = new TalentoHumanoServiceImpl(); // No lo usamos en matrícula, pero ahí está.

        // 2. Crear el gestor del proceso de negocio, inyectándole las dependencias
        GestorMatriculas gestorMatriculas = new GestorMatriculas(
                servicioAcademico,
                servicioFinanciero,
                servicioRecursos,
                servicioEstudiantil
        );

        // 3. Ejecutar el caso de prueba
        // Intentamos matricular al estudiante "EST-1098" en el curso "ING-SOFT-III"
        gestorMatriculas.procesarMatricula("EST-1098", "ING-SOFT-III");
    }
}