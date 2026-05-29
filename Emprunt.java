package Biblio;

public class Emprunt {
    private Livre livr;
    private String nomEmprunteur;
    private String dateEmprunt;
    private boolean retourne;

    public Emprunt(Livre livr, String nomEmprunteur, String dateEmprunt, boolean retourne){
        this.livr = livr;
        this.nomEmprunteur = nomEmprunteur;
        this.dateEmprunt = dateEmprunt;
        this.retourne = retourne;
    }

    public Livre getLivr() {
        return livr;
    }

    public String getNomEmprunteur() {
        return nomEmprunteur;
    }

    public String getDateEmprunt() {
        return dateEmprunt;
    }

    public boolean isRetourne() {
        return retourne;
    }

    public void setLivre(Livre livrr) {
        this.livr = livrr;
    }

    public void setNomEmprunteur(String nomEmprunteur) {
        this.nomEmprunteur = nomEmprunteur;
    }

    public void setDateEmprunt(String dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public void setRetourne(boolean retourne) {
        this.retourne = retourne;
    }

    public String getStatus() {
        if (retourne) {
            return "Retourné";
        } else {
            return "Non retourné";
        }
    }

    @Override
    public String toString() {
        return "Titre du livre: " + livr.getTitre() +
                " | Nom emprunteur: " + getNomEmprunteur() +
                " | Date de l'emprunt: " + getDateEmprunt() +
                " | Statut: " + getStatus();
    }
    
}