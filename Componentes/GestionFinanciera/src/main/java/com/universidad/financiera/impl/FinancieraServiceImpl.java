package com.universidad.financiera.impl;
import com.universidad.financiera.IFinancieraService;

public class FinancieraServiceImpl implements IFinancieraService {
    @Override
    public boolean verificarPazYSalvoFinanciero(String idEstudiante) {
        System.out.println("[FINANCIERA] Consultando Tesorería para " + idEstudiante + "...");
        return true; // Está al día
    }

    @Override
    public void generarOrdenDePago(String idEstudiante, double monto, String concepto) {
        System.out.println("[FINANCIERA] Generando recibo de pago: $" + monto + " por concepto de " + concepto);
    }
}