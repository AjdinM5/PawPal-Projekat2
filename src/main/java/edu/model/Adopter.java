package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa Adopter
public class Adopter {

    @BsonId
    private ObjectId id;
    private String ime;
    private String prezime;
    private String telefon;
    private String adresa;
    private String grad;
    private String tipStanovanja;
    private boolean imaLjubimce;
    private boolean iskustvoSaZivotinjama;

    public Adopter() {}

    // Konstruktor
    public Adopter(String ime, String prezime, String telefon, String adresa, String grad, String tipStanovanja,
                   boolean imaLjubimce, boolean iskustvoSaZivotinjama) {
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
        this.adresa = adresa;
        this.grad = grad;
        this.tipStanovanja = tipStanovanja;
        this.imaLjubimce = imaLjubimce;
        this.iskustvoSaZivotinjama = iskustvoSaZivotinjama;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public String getIme() {
        return ime;
    }
    public String getPrezime() {
        return prezime;
    }
    public String getTelefon() {
        return telefon;
    }
    public String getAdresa() {
        return adresa;
    }
    public String getGrad() {
        return grad;
    }
    public String getTipStanovanja() {
        return tipStanovanja;
    }
    public boolean isImaLjubimce() {
        return imaLjubimce;
    }
    public boolean isIskustvoSaZivotinjama() {
        return iskustvoSaZivotinjama;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setIme(String ime) {
        this.ime = ime;
    }
    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }
    public void setGrad(String grad) {
        this.grad = grad;
    }
    public void setTipStanovanja(String tipStanovanja) {
        this.tipStanovanja = tipStanovanja;
    }
    public void setImaLjubimce(boolean imaLjubimce) {
        this.imaLjubimce = imaLjubimce;
    }
    public void setIskustvoSaZivotinjama(boolean iskustvoSaZivotinjama) {
        this.iskustvoSaZivotinjama = iskustvoSaZivotinjama;
    }

    // Tekstualni prikaz udomitelja
    @Override
    public String toString() {
        return "Adopter{id=" + id + ", ime='" + ime + "', prezime='" + prezime + "', telefon='" + telefon + "', adresa='" + adresa + "', grad='" + grad
                + "', tipStanovanja='" + tipStanovanja + "', imaLjubimce=" + imaLjubimce + ", iskustvoSaZivotinjama=" + iskustvoSaZivotinjama + "}";
    }
}
