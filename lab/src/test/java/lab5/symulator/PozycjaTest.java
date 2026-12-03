package lab5.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiescNull() {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, 10, null);
        assertEquals(0.0, p.getX(), 0.0001);
    }

    @Test
    public void przemiescZero() {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0, 10, new Pozycja(10, 0));
        assertEquals(0.0, p.getX(), 0.0001);
    }

    @Test
    public void przemiescUjemne() {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, -10, new Pozycja(10, 0));
        assertEquals(0.0, p.getX(), 0.0001);
    }
}