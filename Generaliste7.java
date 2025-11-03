// Generaliste7.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Generaliste7 {
    public static void main(String[] args) {
        List<Malade> malades = remplirExemple();

        System.out.println("Ce programme concerne : tri par nbConsultations puis ordre alphabétique pour égalité");
        System.out.println("Avant tri :");
        afficherListe(malades);

        // Comparator : d'abord par nbConsultations croissant, ensuite par nom alphabétique
        Comparator<Malade> cmp = Comparator
                .comparingInt(Malade::getNbConsultations)
                .thenComparing(Malade::getNom, String.CASE_INSENSITIVE_ORDER);

        Collections.sort(malades, cmp);

        System.out.println("\nAprès tri (consultations croissant, puis nom alphabétique) :");
        afficherListe(malades);
    }

    private static void afficherListe(List<Malade> malades) {
        System.out.println("Il y a " + malades.size() + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m);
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
        ps.add(new Malade("Awa", 2));         // même nb que "Cheikh" et "Oumar" pour voir le tie-break
        ps.add(new Malade("omar", 2));        // test casse-insensitive (ordre : Awa, Cheikh, omar, Oumar selon case-insensitive)
        return ps;
    }
}
