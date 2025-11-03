// Generaliste3.java
import java.util.LinkedList;
import java.util.List;

public class Generaliste3 {
    public static void main(String[] args) {
        List<Malade> malades = entrerMalades(); // méthode identique à Generaliste2 (mais retourne LinkedList ici)

        System.out.println("Ce programme concerne : utilisation d'une LinkedList");
        System.out.println("Il y a " + malades.size() + " Malades");
        double total = 0.0;
        for (Malade m : malades) {
            System.out.println(m.getNom() + ", " + m.getNbConsultations() + " consultations pour intoxication alimentaire");
            total += m.getNbConsultations();
        }
        System.out.println("Nombre moyen de consultations pour intoxication alimentaire : " + (total / malades.size()));
    }

    public static List<Malade> entrerMalades() {
        List<Malade> ps = new LinkedList<>();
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
}

