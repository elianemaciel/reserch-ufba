package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraComercialTest {

    @Test
    public void testCalcularPrecoComDescontoDescontoValido() {
        CalculadoraComercial calculadoraComercial = new CalculadoraComercial();
        double result = calculadoraComercial.calcularPrecoComDesconto(100.0, 10.0);
        assertEquals(90.0, result, 0.001);
    }

    @Test
    public void testCalcularPrecoComDescontoDescontoLimiteMaximo() {
        CalculadoraComercial calculadoraComercial = new CalculadoraComercial();
        double result = calculadoraComercial.calcularPrecoComDesconto(100.0, 100.0);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testCalcularPrecoComDescontoDescontoNegativoInvalido() {
        CalculadoraComercial calculadoraComercial = new CalculadoraComercial();
        double result = calculadoraComercial.calcularPrecoComDesconto(100.0, -10.0);
        assertEquals(-1.0, result, 0.001);
    }
}