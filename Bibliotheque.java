package Biblio;
import java.util.ArrayList;

public class Bibliotheque {
    private ArrayList<Livre> livres = new ArrayList<>();
    private ArrayList<Emprunt> emprunts = new ArrayList<>();
    public  void ajouterLivre(Livre livre){
        livres.add(livre);
    }

    public boolean livreExiste(int id) {
        for (Livre l : livres) {
            if (l.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public void ajouterEmprunt(int idLivre, String nomEmprunteur, String dateEmprunt) {
        for (Livre e : livres) {
            if (e.getId() == idLivre) {
                if (e.isDispo()) {
                    e.setDispo(false);
                    Emprunt emprunt = new Emprunt(e, nomEmprunteur, dateEmprunt, false);
                    emprunts.add(emprunt);
                    System.out.println("Emprunt effectué avec succès !");
                } else {
                    System.out.println("Le livre n'est pas disponible !");
                }
                return;
            }
        }
        System.out.println("Ce livre n'est pas en bibliothèque !");
    }

    public void chercherLivre(String nomLivre) {
        boolean trouve = false;
        for (Livre l : livres) {
            if (l.getTitre().toLowerCase().contains(nomLivre.toLowerCase())) {
                System.out.println(l);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Ce livre n'est pas disponible en Bibliothèque !");
        }
    }

    public void retourner(int idLivre) {
        boolean reto = false;
        for (Emprunt e : emprunts) {
            if (e.getLivr().getId() == idLivre && !e.isRetourne()) {
                e.setRetourne(true);
                e.getLivr().setDispo(true);
                reto = true;
                System.out.println("Le livre a été retourné !");
                break;
            }
        }
        if (!reto) {
            System.out.println("Ce livre n'est pas en cours d'emprunt.");
        }
    }

    public void listerLivres() {
        if (livres.isEmpty()) {
            System.out.println("Aucun livre dans la bibliothèque.");
        } else {
            livres.forEach(System.out::println);
        }
    }

    public void listerEmprunts() {
        if (emprunts.isEmpty()) {
            System.out.println("Aucun emprunt enregistré.");
        } else {
            emprunts.forEach(System.out::println);
        }
    }
}