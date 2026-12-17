package lab5.symulator;

public enum RodzajSilnika
{
    BENZYNOWY("Toyota", "1.6 benzyna", 6500),
    DIESEL("Volkswagen", "2.0 TDI", 4500);

    private final String producent;
    private final String model;
    private final int maxObroty;

    RodzajSilnika(String producent, String model, int maxObroty)
    {
        this.producent = producent;
        this.model = model;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz()
    {
        return new Silnik(producent, model, maxObroty);
    }

    @Override
    public String toString()
    {
        return model;
    }
}