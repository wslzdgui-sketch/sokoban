public class Main {
    public static void main(String[] args) {
        System.out.println("=== PROJET SOKOBAN+ ===");

        // Liste des niveaux disponibles dans le dossier "niveaux/"
        String[] fichiers = {
                "niveau1.json",
                "niveau2.json",
                "niveau3.json"
        };

        Level niveau = null;
        boolean niveauTrouve = false;

        // Essaie de charger chaque fichier
        for (String fichier : fichiers) {
            try {
                System.out.println("\nEssaie de charger: niveaux/" + fichier);
                niveau = Loader.load(fichier);
                niveauTrouve = true;
                break; // Arrête au premier qui marche
            } catch (Exception e) {
                System.out.println("Échec pour " + fichier);
                // Continue avec le fichier suivant
            }
        }

        // Si aucun fichier trouvé
        if (!niveauTrouve) {
            System.out.println("\n⚠️  Aucun fichier niveau trouvé dans 'niveaux/' !");
            System.out.println("Création d'un niveau manuel...");

            niveau = new Level();
            niveau.nom = "Test Manuel";
            niveau.energieInitiale = 15;
            niveau.grille = new String[] {
                    "########",
                    "#@     #",
                    "#  o   #",
                    "#  .   #",
                    "########"
            };
        }

        // Lance le jeu
        Game jeu = new Game(niveau);
        jeu.run();

        System.out.println("\n=== FIN DU JEU ===");
    }
}