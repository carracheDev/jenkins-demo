package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatriceTest {

    @Test
    void testerAddition() {
        Calculatrice calculatrice = new Calculatrice();

        int resultat = calculatrice.additionner(5, 3);

        assertEquals(8, resultat);
    }

    @Test
    void testerMultiplication() {
        Calculatrice calculatrice = new Calculatrice();

        int resultat = calculatrice.multiplier(4, 3);

        assertEquals(12, resultat);
    }
}
