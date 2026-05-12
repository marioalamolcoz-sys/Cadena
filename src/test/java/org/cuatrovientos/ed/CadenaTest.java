package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CadenaTest {

    Cadena c = new Cadena();

    @Test
    public void testLongitud() {
        assertEquals(4, c.longitud("hola")); // FUNCIONA
        assertEquals(10, c.longitud("hola")); // FALLA 
    }

    @Test
    public void testVocales() {
        assertEquals(3, c.vocales("murcielago")); // FUNCIONA
        assertEquals(5, c.vocales("murcielago")); // FALLA 
    }

    @Test
    public void testInvertir() {
        assertEquals("aloh", c.invertir("hola")); // FUNCIONA
        assertEquals("hola", c.invertir("hola")); // FALLA 
    }

    @Test
    public void testContarLetra() {
        assertEquals(3, c.contarLetra("banana", 'a')); // FUNCIONA
        assertEquals(5, c.contarLetra("banana", 'a')); // FALLA 
    }
}