package entity;
public class Vehicule {

    private int id;
    private String marque;
    private String modele;
    private int kilometrage;
    private Double tarif;
    public Vehicule(String marque, String modele, int kilometrage, Double tarif) {
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = kilometrage;
        this.tarif = tarif;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public String getModele() {
        return modele;
    }
    public void setModele(String modele) {
        this.modele = modele;
    }
    public int getKilometrage() {
        return kilometrage;
    }
    public void setKilometrage(int kilometrage) {
        this.kilometrage = kilometrage;
    }
    public Double getTarif() {
        return tarif;
    }
    public void setTarif(Double tarif) {
        this.tarif = tarif;
    }
    public String toString() {
        return "Vehicule [id=" + id + ", marque=" + marque + ", modele=" + modele + ", kilometrage=" + kilometrage
                + ", tarif=" + tarif + "]";
    }
    
}