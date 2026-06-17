import java.util.Scanner;

/**
 * Boucle principale du jeu.
 */
public class Game {
    private Grid grid;
    private boolean running;

    public Game(Level niveau) {
        this.grid = new Grid(niveau);
        this.running = true;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== CONTROLES ===");
        System.out.println("z : monter");
        System.out.println("s : descendre");
        System.out.println("q : gauche");
        System.out.println("d : droite");
        System.out.println("quit : quitter\n");

        while (running) {
            // Affiche la grille
            grid.afficher();

            // Affiche les stats
            System.out.println("Énergie: " + grid.getJoueur().getEnergie());
            System.out.println("Bombes: " + grid.getJoueur().getBombes());

            // Demande une commande
            System.out.print("\n> ");
            String commande = scanner.nextLine().trim().toLowerCase();

            // Traite la commande
            if (commande.equals("quit")) {
                running = false;
                System.out.println("Au revoir !");
            } else if (commande.equals("z")) {
                grid.deplacerJoueur(-1, 0);
            } else if (commande.equals("s")) {
                grid.deplacerJoueur(1, 0);
            } else if (commande.equals("q")) {
                grid.deplacerJoueur(0, -1);
            } else if (commande.equals("d")) {
                grid.deplacerJoueur(0, 1);
            } else {
                System.out.println("Commande inconnue: " + commande);
            }

            // Vérifie si perdu (plus d'énergie)
            if (grid.getJoueur().getEnergie() <= 0) {
                System.out.println("💀 PLUS D'ÉNERGIE ! Vous avez perdu.");
                running = false;
            }
        }

        scanner.close();
    }
}