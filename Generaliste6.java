// Generaliste6.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Generaliste6 {
    public static void main(String[] args) {
        List<Malade> malades = remplirExemple();

        System.out.println("Ce programme concerne : tri par nombre de consultations (croissant)");
        System.out.println("Avant tri :");
        afficherListe(malades);

        // tri (utilise Malade.compareTo)
        Collections.sort(malades);

        System.out.println("\nAprès tri (par nbConsultations croissant) :");
        afficherListe(malades);
    }

    private static void afficherListe(List<Malade> malades) {
        System.out.println("Il y a " + malades.size() + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m); // toString()
            total += m.getNbConsultations();
        }
        System.out.println("Nombre moyen de consultations pour intoxication alimentaire : " + (total / malades.size()));
    }

    public static List<Malade> remplirExemple() {
        List<Malade> ps = new ArrayList<>();
        ps.add(new Malade("Moussa", 7));
        ps.add(new Malade("Aminata", 4));
        ps.add(new Malade("Oumar", 2));
        ps.add(new Malade("Fanta", 0));
        ps.add(new Malade("Saliou", 5));
        ps.add(new Malade("Alassane", 6));
        ps.add(new Malade("Cheikh", 2));
        return ps;
    }
}
