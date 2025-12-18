package com.universidad.financiera;

public interface IFinancieraService {
    /**
     * Verifica si el estudiante está al día con sus pagos (Tesorería).
     */
    boolean verificarPazYSalvoFinanciero(String idEstudiante);

    /**
     * Genera una orden de pago (Recibo) por un concepto.
     */
    void generarOrdenDePago(String idEstudiante, double monto, String concepto);
}