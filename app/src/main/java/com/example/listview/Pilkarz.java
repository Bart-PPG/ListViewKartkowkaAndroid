package com.example.listview;

public class Pilkarz {
    private String imie;
    private String Nazwisko;
    private String pozycja;
    private int numerZawodnika;
    private int ileMinutNaBoisku;
    private boolean czyGraWReprezentacji;

    public Pilkarz(String imie, String nazwisko, String pozycja, int numerZawodnika, int ileMinutNaBoisku, boolean czyGraWReprezentacji) {
        this.imie = imie;
        Nazwisko = nazwisko;
        this.pozycja = pozycja;
        this.numerZawodnika = numerZawodnika;
        this.ileMinutNaBoisku = ileMinutNaBoisku;
        this.czyGraWReprezentacji = czyGraWReprezentacji;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return Nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        Nazwisko = nazwisko;
    }

    public String getPozycja() {
        return pozycja;
    }

    public void setPozycja(String pozycja) {
        this.pozycja = pozycja;
    }

    public int getNumerZawodnika() {
        return numerZawodnika;
    }

    public void setNumerZawodnika(int numerZawodnika) {
        this.numerZawodnika = numerZawodnika;
    }

    public int getIleMinutNaBoisku() {
        return ileMinutNaBoisku;
    }

    public void setIleMinutNaBoisku(int ileMinutNaBoisku) {
        this.ileMinutNaBoisku = ileMinutNaBoisku;
    }

    public boolean isCzyGraWReprezentacji() {
        return czyGraWReprezentacji;
    }

    public void setCzyGraWReprezentacji(boolean czyGraWReprezentacji) {
        this.czyGraWReprezentacji = czyGraWReprezentacji;
    }

    @Override
    public String toString() {
        return
                imie + " "+
                Nazwisko + '\n' +
                "pozycja: " + pozycja + '\n' +
                "numer zawodnika: " + numerZawodnika+ '\n' +
                "ile minut na boisku: " + ileMinutNaBoisku+ "min"+ '\n' +
                (czyGraWReprezentacji? "Gra w reprezentacji":"Nie gra w reprezentracji");
    }
}
