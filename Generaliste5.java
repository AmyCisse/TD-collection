// Generaliste5.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Generaliste5 {
    public static void main(String[] args) {
        List<Malade> malades = entrerMaladesDepuisClavier();

        System.out.println("Ce programme concerne : affichage via toString");
        System.out.println("Il y a " + malades.size() + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m); // utilise m.toString()
            total += m.getNbConsultations();
        }
        System.out.println("Nombre moyen de consultations pour intoxication alimentaire : " + (total / malades.size()));
    }

    // ici saisie au clavier terminée par "stop"
    public static List<Malade> entrerMaladesDepuisClavier() {
        Scanner sc = new Scanner(System.in);
        List<Malade> list = new ArrayList<>();
        while (true) {
            System.out.print("Veuillez entrer le nom d'un Malade (ou 'stop' pour terminer) : ");
            String nom = sc.nextLine().trim();
            if ("stop".equalsIgnoreCase(nom)) break;
            System.out.print("Veuillez entrer le nombre de consultations pour intoxication alimentaire : ");
            int nb;
            while (true) {
                String s = sc.nextLine().trim();
                try {
                    nb = Integer.parseInt(s);
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Erreur : entrez un entier. Réessayez : ");
                }
            }
            list.add(new Malade(nom, nb));
        }
        sc.close();
        return list;
    }
}
