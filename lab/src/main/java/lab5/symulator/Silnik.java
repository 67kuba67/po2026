package lab5.symulator;

public class Silnik extends Komponent
{
    private final int maxObroty;
    private int obroty;

    public Silnik(String producent, String model)
    {
        this(producent, model, 5000);
    }

    public Silnik(String producent, String model, int maxObroty)
    {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom()
    {
        obroty = 800;
        System.out.println("silnik uruchomiony.");
        System.out.println("obroty = " + obroty);
    }
    public void zatrzymaj()
    {
        obroty = 0;
        System.out.println("silnik zatrzymany.");
        System.out.println("obroty = " + obroty);
    }
    public void zwiekszObroty()
    {
        if (obroty == 0) return;
        obroty = obroty + 100;
        if (obroty > maxObroty) obroty = maxObroty;
        System.out.println("obroty = " + obroty);
    }
    public void zmniejszObroty()
    {
        if (obroty == 0) return;
        obroty = obroty - 100;
        if (obroty < 800) obroty = 800;
        System.out.println("obroty = " + obroty);
    }

    public int getObroty()
    {
        return obroty;
    }
}
