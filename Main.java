package Biblio;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Bibliotheque laBiblio = new Bibliotheque();
        Scanner input = new Scanner(System.in);
        System.out.println("---Bienvenu sur le Gestionnaire de Bibliotheque---");
        while (true) {
            System.out.println("\nQuelle opération voulez vous effectuer ?");
            System.out.println(" 1. Lister les livres \n 2. Lister les Emprunts \n 3. Faire un emprunt \n 4. Retourner un livre \n 5. Enregistrer un livre  \n 6. Rechercher un livre \n 7. Quitter");
            int select = readInt(input, "Entrez le chiffre correspondant: ");
            
            if (select == 1){
                laBiblio.listerLivres();
            } else if (select == 2) {
                laBiblio.listerEmprunts();
            } else if (select == 3) {
                int idLivre = readInt(input, "Quel livre (entrez son ID) voulez-vous emprunter ?: ");
                System.out.print("Votre nom et prénom svp: ");
                String nomEmp = input.nextLine();
                System.out.print("La date de l'emprunt: ");
                String dateEmp = input.nextLine();
                laBiblio.ajouterEmprunt(idLivre, nomEmp, dateEmp);

            } else if (select == 4) {
                int idLivre = readInt(input, "L'identifiant (ID) du livre que vous voulez rendre svp: ");
                laBiblio.retourner(idLivre);

            } else if (select == 5) {
                int idLivre = readInt(input, "Entrez l'id du livre: ");
                if (laBiblio.livreExiste(idLivre)) {
                    System.out.println("Erreur: Un livre avec cet identifiant existe déjà !");
                } else {
                    System.out.print("Entrez le nom du livre: ");
                    String nomLivre = input.nextLine();
                    System.out.print("Qui est l'auteur du livre ?: ");
                    String nomAuteur = input.nextLine();
                    System.out.print("La date de parution: ");
                    String dateParru = input.nextLine();
                    boolean dispoLivre = true;
                    Livre livre = new Livre(idLivre, nomAuteur, nomLivre, dateParru, dispoLivre);
                    laBiblio.ajouterLivre(livre);
                    System.out.println("Livre enregistré avec succès !");
                }

            } else if (select == 6) {
                System.out.print("Entrez le titre du livre à rechercher: ");
                String nomLivre = input.nextLine();
                laBiblio.chercherLivre(nomLivre);

            } else if (select == 7){
                System.out.println("Au revoir !");
                break;
            } else {
                System.out.println("Cette option n'existe pas !");
            }
        }
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Erreur: Veuillez entrer un nombre entier valide.");
            }
        }
    }
}

