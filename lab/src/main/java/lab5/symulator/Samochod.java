package lab5.symulator;

public class Samochod
{
    private String model;
    private String nrRejestracyjny;
    private double waga;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;

    public Samochod(String model, String nrRejestracyjny, double waga,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja)
    {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void wlacz()
    {
        silnik.uruchom();
    }

    public void wylacz()
    {
        silnik.zatrzymaj();
        skrzynia.zeruj();
    }

    public double getPredkosc()
    {
        return 0.01 * silnik.getObroty() * skrzynia.getAktualnyBieg();
    }

    public String getModel()
    {
        return model;
    }

    public String getNrRejestracyjny()
    {
        return nrRejestracyjny;
    }

    public double getWaga()
    {
        return waga;
    }

    public Silnik getSilnik()
    {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia()
    {
        return skrzynia;
    }

    public Pozycja getPozycja()
    {
        return pozycja;
    }

    @Override
    public String toString()
    {
        return model + " (" + nrRejestracyjny + ")";
    }

    public static void main(String[] args)
    {
        Silnik silnik = new Silnik("Opel", "2.2");
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "R5");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("R", "28", sprzeglo);
        Pozycja pozycja = new Pozycja();

        Samochod samochod = new Samochod("Opel Omega", "KR 11111", 1500, silnik, skrzynia, pozycja);

        samochod.wlacz();

        try
        {
            sprzeglo.wcisnij();
            skrzynia.zwiekszBieg();
            skrzynia.zwiekszBieg();
            skrzynia.zmniejszBieg();
            sprzeglo.zwolnij();

            skrzynia.zwiekszBieg();
        }
        catch (Exception e)
        {
            System.out.println("blad: " + e.getMessage());
        }

        Pozycja cel = new Pozycja(10, 5);
        pozycja.przemiesc(0.1, 20, cel);
        System.out.println(pozycja.getPozycja());

        System.out.println("silnik: " + silnik.getProducent() + " " + silnik.getModel() + " " + silnik.getObroty());
        System.out.println("bieg: " + skrzynia.getAktualnyBieg());
        System.out.println("sprzeglo wcisniete: " + sprzeglo.getStanSprzegla());
        System.out.println("pozycja: " + pozycja.getPozycja());

        samochod.wylacz();
    }
}