package tp3_java_3;

import java.util.HashSet;
import java.util.Set;
public class Biblio {



    private static int compteur = 0;
    private final int id;
    private String nom;
    private Set<Livre> collection = new HashSet<>();

    public Biblio(String nom) {
        this.id = ++compteur;
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public Set<Livre> getCollection() { return collection; }

    public void ajouterLivre(Livre livre) {
        collection.add(livre);
    }

    @Override
    public String toString() {
        return "Bibliotheque[id=" + id +
               ", nom=" + nom +
               ", taille=" + collection.size() +
               "]";
    }
}
