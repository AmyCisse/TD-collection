// Generaliste1.java
import java.util.Scanner;

public class Generaliste1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        Malade[] malades = new Malade[3];

        System.out.println("Ce programme concerne : tableau de 3 Malades");

        for (int i = 0; i < malades.length; i++) {
            System.out.print("Veuillez entrer le nom d'un Malade : ");
            String nom = sc.nextLine().trim();
            System.out.print("Veuillez entrer le nombre de consultations pour intoxication alimentaire : ");
            // Lecture sécurisée d'un entier
            int nb;
            while (true) {
                String s = sc.nextLine().trim();
                try {
                    nb = Integer.parseInt(s);
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Erreur : entrez un nombre entier. Réessayez : ");
                }
            }
            malades[i] = new Malade(nom, nb);
        }

        // affichage
        System.out.println("Il y a " + malades.length + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m.getNom() + ", " + m.getNbConsultations() + " consultations pour intoxication alimentaire");
            total += m.getNbConsultations();
        }
        double moyenne = total / malades.length;
        System.out.println("Nombre moyen de consultations pour intoxication alimentaire : " + moyenne);
        sc.close();
    }
}
