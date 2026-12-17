package lab5.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Samochod extends Thread
{
    private String model;
    private String nrRejestracyjny;
    private double waga;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private volatile Pozycja cel;

    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();

    public Samochod(String model, String nrRejestracyjny, double waga,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja)
    {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;

        setDaemon(true);
        start();
    }

    public void jedzDo(Pozycja nowyCel)
    {
        this.cel = nowyCel;
    }

    @Override
    public void run()
    {
        double dt = 0.1;
        while (true)
        {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa))
            {
                pozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try
            {
                Thread.sleep(100);
            }
            catch (InterruptedException e)
            {
                return;
            }
        }
    }

    public void addListener(SamochodListener l)
    {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l)
    {
        listeners.remove(l);
    }

    private void notifyListeners()
    {
        for (SamochodListener l : listeners)
        {
            l.update();
        }
    }

    public void wlacz()
    {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz()
    {
        silnik.zatrzymaj();
        skrzynia.zeruj();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception
    {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception
    {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu()
    {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu()
    {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo()
    {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo()
    {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public double getPredkosc()
    {
        if (skrzynia.getSprzeglo().getStanSprzegla())
        {
            return 0;
        }
        return 0.05 * silnik.getObroty() * skrzynia.getAktualnyBieg();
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

    public static void main(String[] args) throws Exception
    {
        Samochod s = new Samochod("Opel Omega", "KR 11111", 1500,
                new Silnik("Opel", "2.2"),
                new SkrzyniaBiegow("R", "28", new Sprzeglo("Sachs", "R5")),
                new Pozycja());

        s.wlacz();
        s.wcisnijSprzeglo();
        s.zwiekszBieg();
        s.zwolnijSprzeglo();

        s.jedzDo(new Pozycja(300, 200));

        for (int i = 0; i < 20; i++)
        {
            System.out.println(s.getPozycja().getPozycja());
            Thread.sleep(100);
        }
    }
}