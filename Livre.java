package Biblio;
public class Livre {
    private int id;
    private String auteur;
    private String titre;
    private String dateParution;
    private boolean dispo;

    public Livre(int id, String auteur, String titre, String dateParution, boolean dispo) {
        this.id = id;
        this.auteur = auteur;
        this.titre = titre;
        this.dateParution = dateParution;
        this.dispo = dispo;
    }

    public String getAuteur() {
        return auteur;
    }

    public String getTitre() {
        return titre;
    }

    public String getDateParution() {
        return dateParution;
    }

    public int getId() {
        return id;
    }

    public boolean isDispo() {
        return dispo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDispo(boolean dispo) {
        this.dispo = dispo;
    }

    public String etatDispo() {
        if (isDispo()) {
            return "le livre est disponible";
        } else {
            return "Le livre n'est pas disponible !";
        }
    }

    @Override
    public String toString() {
        return "Identifiant: " + id + " | Titre: " + titre + " | Auteur: " + auteur + " | Date de parution: " + dateParution;
    }
}