// Generaliste2.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Generaliste2 {
    public static void main(String[] args) {
        // Option A : obtenir la liste prédéfinie (pratique pour tests)
        List<Malade> malades = entrerMalades();

        // Option B : décommentez la ligne suivante pour saisir depuis le clavier
        // List<Malade> malades = entrerMaladesDepuisClavier();

        System.out.println("Ce programme concerne : utilisation d'une List (ArrayList)");
        System.out.println("Il y a " + malades.size() + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m.getNom() + ", " + m.getNbConsultations() + " consultations pour intoxication alimentaire");
            total += m.getNbConsultations();
        }
        System.out.println("Nombre moyen de consultations pour intoxication alimentaire : " + (total / malades.size()));
    }

    // méthode "triche" : retourne une ArrayList remplie (15 malades par ex.)
    public static List<Malade> entrerMalades() {
        List<Malade> ps = new ArrayList<>();
        ps.add(new Malade("Moussa", 7));
        ps.add(new Malade("Fanta", 0));
        ps.add(new Malade("Oumar", 2));
        ps.add(new Malade("Aminata", 4));
        ps.add(new Malade("Fatou", 1));
        ps.add(new Malade("Ibrahima", 3));
        ps.add(new Malade("Mariama", 2));
        ps.add(new Malade("Saliou", 5));
        ps.add(new Malade("Awa", 0));
        ps.add(new Malade("Alassane", 6));
        ps.add(new Malade("Ndeye", 1));
        ps.add(new Malade("Cheikh", 2));
        ps.add(new Malade("Ousmane", 4));
        ps.add(new Malade("Khady", 0));
        ps.add(new Malade("Seynabou", 3));
        return ps;
    }

    // Méthode alternative : saisie au clavier (non utilisée par défaut)
    @SuppressWarnings("unused")
    private static List<Malade> entrerMaladesDepuisClavier() {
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
