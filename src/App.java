import java.util.ArrayList;
import entity.Vehicule;
import service.VehiculeService;
import view.View;
public class App {

    public static void main(String[] args) throws Exception {
        int choix;
        do {
               choix=View.Menu();
           switch (choix) {
            case 1:
                int erreur=0;
                Vehicule vehicule=View.SaisieVehicule();
                boolean result1=VehiculeService.Vkilo(vehicule.getKilometrage());
                boolean result2=VehiculeService.Vtarif(vehicule.getTarif());
                if (!result1) {
                    erreur++;
                   System.out.println("Le kilometrage doit etre positif");
                }
                if (!result2) {
                    erreur++;
                   System.out.println("Le tarif doit etre positif et non nul");
                }
                if (erreur==0) {
                    
                    boolean result= VehiculeService.Ajouter(vehicule);
                    if (result) {
                      System.out.println("Vehicule ajoutee avec success...");  
                    }
                }
                
                break;
            case 2:
                ArrayList<Vehicule> vehicules=VehiculeService.getAll();
                View.AfficheVehicules(vehicules);            
                break;
            case 3:
                ArrayList<Vehicule> Vmins=VehiculeService.RechercheVmin();
                if (Vmins==null) {
                    System.out.println("Aucun Vehicule");
                }else{
                    View.AfficheVehicules(Vmins);
                }
                
                break;
            case 4:
                Double moyenne=VehiculeService.getMoyenTarif();
                if (moyenne==null){
                    System.out.println("Aucun vehicule");
                } else {
                        View.AfficheMoyenne(moyenne);
                }
                break;
            default:
                System.out.println("Saisissez un choix valide");
                break;
           } 
        } while (choix!=5);
    }
}
