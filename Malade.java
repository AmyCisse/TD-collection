// Malade.java
public class Malade implements Comparable<Malade> {
    private String nom;
    private int nbConsultations; // nombre de consultations pour intoxication alimentaire

    public Malade(String nom, int nbConsultations) {
        this.nom = nom;
        this.nbConsultations = nbConsultations;
    }

    // getters / setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNbConsultations() {
        return nbConsultations;
    }

    public void setNbConsultations(int nbConsultations) {
        this.nbConsultations = nbConsultations;
    }

    // toString pour un affichage lisible
    @Override
    public String toString() {
        // exemple : "Malade Aminata has 5 fois été intoxiqué(e)"
        return "Malade " + nom + " has " + nbConsultations + " fois été intoxiqué(e)";
    }

    // Comparable : tri par nombre de consultations (croissant)
    @Override
    public int compareTo(Malade other) {
        return Integer.compare(this.nbConsultations, other.nbConsultations);
    }

    // equals/hashCode (si on veut utiliser dans des collections basées sur hash)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Malade)) return false;
        Malade m = (Malade) o;
        return nbConsultations == m.nbConsultations && (nom != null ? nom.equals(m.nom) : m.nom == null);
    }

    @Override
    public int hashCode() {
        int result = (nom != null) ? nom.hashCode() : 0;
        result = 31 * result + nbConsultations;
        return result;
    }
}
