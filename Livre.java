import java.util.Objects;

/**
 * Classe représentant un livre dans la bibliothèque.
 * Chaque livre est identifié de manière unique par son ISBN.
 * 
 * @author Dr. Oussama BEN KHIROUN
 * @version 1.0
 */
public class Livre implements Comparable<Livre> {
    
    // =============== ATTRIBUTS ===============
    private String isbn;              // Identifiant unique international
    private String titre;              // Titre du livre
    private String auteur;             // Nom de l'auteur
    private int anneePublication;      // Année de parution
    
    // =============== CONSTRUCTEUR ===============
    /**
     * Constructeur initialisant tous les attributs d'un livre.
     * 
     * @param isbn L'identifiant unique du livre
     * @param titre Le titre du livre
     * @param auteur Le nom de l'auteur
     * @param anneePublication L'année de publication
     */
    public Livre(String isbn, String titre, String auteur, int anneePublication) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
    }
    
    // =============== GETTERS ===============
    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnneePublication() { return anneePublication; }
    
    // =============== SETTERS ===============
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public void setAnneePublication(int anneePublication) { this.anneePublication = anneePublication; }
    
    // =============== MÉTHODE toString() ===============
    @Override
    public String toString() {
        return "[" + isbn + "] " + titre + " - " + auteur + " (" + anneePublication + ")";
    }
    
    // =============== MÉTHODE equals() ===============
    /**
     * Compare deux livres en utilisant leur ISBN.
     * Deux livres sont considérés comme égaux s'ils ont le même ISBN.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return Objects.equals(this.isbn, livre.isbn);
    }
    
    // =============== MÉTHODE hashCode() ===============
    /**
     * Retourne le code de hachage du livre basé sur son ISBN.
     * Respecte le contrat : si deux objets sont égaux selon equals(),
     * ils doivent avoir le même hashCode().
     */
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
    
    // =============== INTERFACE Comparable ===============
    /**
     * Compare ce livre avec un autre selon l'ordre alphabétique des titres.
     * C'est l'ordre "naturel" pour les livres.
     */
    @Override
    public int compareTo(Livre autreLivre) {
        return this.titre.compareTo(autreLivre.titre);
    }
}
