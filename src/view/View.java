
package view;
import java.util.ArrayList;
import entity.Vehicule;

public final class View {

    private View() {
    }
    public static Vehicule SaisieVehicule(){
        String marque=System.console().readLine("Entrer la marque \n");
        String modele=System.console().readLine("Entrer la modele \n");
        int kilo=Integer.parseInt(System.console().readLine("Entrer le kilometrage \n"));
        Double tarif=Double.parseDouble(System.console().readLine("Entrer le tarif \n"));
        Vehicule vehicule=new Vehicule(marque, modele, kilo, tarif); 
        return vehicule;   
    }
    public static void AfficheVehicules(ArrayList<Vehicule> vehicules){
        if (vehicules.isEmpty()) {
            System.out.println("Aucun vehicule");
        } else {
            for (Vehicule veh: vehicules) {
                System.out.println(veh.toString());
            }
        }
    }
    public static void AfficheMoyenne(Double moyenne){
        System.out.println("Tarif moyen: "+moyenne+"$/jour");
    }
    public static int Menu(){
        System.out.println("1- Ajouter un vehicule\n");
        System.out.println("2- Lister les vehicule de la flottes\n");
        System.out.println("3- Afficher le ou les vehicules avec le moins de kilometrage\n");
        System.out.println("4- Afficher la moyenne de tarif journalier\n");
        System.out.println("5- Quitter");
        int choix;
        do {
           choix=Integer.parseInt(System.console().readLine("Entrer le choix \n"));
        } while (choix<=0);
        return choix;



    }
    
}
