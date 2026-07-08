package service;
import java.util.ArrayList;
import entity.Vehicule;

public final class VehiculeService {
    private static ArrayList<Vehicule> vehicules=new ArrayList<Vehicule>();
    private VehiculeService() {
    }
    public static boolean Ajouter(Vehicule vehicule){
        vehicule.setId(vehicules.size()+1);
        vehicules.add(vehicule);
        return true;
    }
    public static ArrayList<Vehicule> getAll(){
        return vehicules;
    }
    public static boolean Vtarif(Double tarif){
        if (tarif>0) {
            return true;
        }else{
            return false;
        }
    }
     public static boolean Vkilo(int kilo){
        if (kilo>=0) {
            return true;
        }else{
            return false;
        }
    }
    public static ArrayList<Vehicule> RechercheVmin(){
        ArrayList<Vehicule> Vmins= new ArrayList<Vehicule>();
        
        if (vehicules.isEmpty()) {
            return null;
        } else {
            Vehicule Vmin=vehicules.get(0);
             for (Vehicule veh : vehicules) {
            if (Vmin.getKilometrage()>veh.getKilometrage()) {
                Vmin=veh;
            } 
        }
        int kilo=Vmin.getKilometrage();
        for (Vehicule veh : vehicules) {
            if (kilo==veh.getKilometrage()) {
                Vmins.add(veh);
            }
        }
        return Vmins;
        }
        
       
    }
    public static Double getMoyenTarif(){
        Double somme=0.0;
        if (vehicules.isEmpty()) {
            return null;
        } else {
           for (Vehicule veh : vehicules) {
                somme=somme+veh.getTarif();
           } 
           return somme/vehicules.size();
        }
    }

    
}
