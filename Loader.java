import java.nio.file.*;
import java.util.*;

/**
 * Charge un niveau depuis un fichier texte dans le dossier "niveaux/".
 */
public class Loader {

    public static Level load(String filename) {
        try {
            // Ajoute le dossier "niveaux/" devant le nom du fichier
            String cheminComplet = "niveaux/" + filename;

            // Vérifie si le fichier existe
            Path chemin = Path.of(cheminComplet);
            if (!Files.exists(chemin)) {
                System.out.println("⚠️  Fichier non trouvé: " + cheminComplet);
                System.out.println("Essaie sans dossier 'niveaux/'...");
                chemin = Path.of(filename); // essaie sans le dossier
            }

            // Lit toutes les lignes du fichier
            List<String> lignes = Files.readAllLines(chemin);

            // ---- Phase 1: Trouver les infos dans le JSON ----
            String nom = "";
            int energie = 0;
            List<String> grilleLignes = new ArrayList<>();
            boolean dansGrille = false;

            for (String ligne : lignes) {
                ligne = ligne.trim();

                if (ligne.startsWith("\"nom\":")) {
                    nom = extraireValeur(ligne);
                } else if (ligne.startsWith("\"energieInitiale\":")) {
                    String energieStr = extraireValeur(ligne);
                    energie = Integer.parseInt(energieStr);
                } else if (ligne.startsWith("\"grille\":")) {
                    dansGrille = true;
                } else if (dansGrille) {
                    if (ligne.equals("[") || ligne.equals("]")) {
                        continue;
                    }

                    if (ligne.startsWith("\"")) {
                        String ligneGrille = ligne.replace("\"", "").replace(",", "");
                        grilleLignes.add(ligneGrille);
                    }
                }
            }

            // Vérifications
            if (nom.isEmpty()) {
                throw new RuntimeException("Nom du niveau non trouvé");
            }

            if (grilleLignes.isEmpty()) {
                throw new RuntimeException("Grille vide");
            }

            // ---- Phase 2: Créer l'objet Level ----
            Level niveau = new Level();
            niveau.nom = nom;
            niveau.energieInitiale = energie;
            niveau.grille = grilleLignes.toArray(new String[0]);

            System.out.println("✅ Niveau '" + nom + "' chargé depuis " + chemin.getFileName());

            return niveau;

        } catch (Exception e) {
            System.out.println("❌ ERREUR lors du chargement: " + e.getMessage());
            return creerNiveauSecours();
        }
    }

    /**
     * Extrait une valeur d'une ligne JSON.
     */
    private static String extraireValeur(String ligne) {
        int indexDeuxPoints = ligne.indexOf(":");
        if (indexDeuxPoints == -1)
            return "";

        String valeur = ligne.substring(indexDeuxPoints + 1).trim();
        valeur = valeur.replace("\"", "").replace(",", "");
        return valeur;
    }

    /**
     * Crée un niveau de secours.
     */
    private static Level creerNiveauSecours() {
        System.out.println("Création d'un niveau de secours...");

        Level secours = new Level();
        secours.nom = "Secours";
        secours.energieInitiale = 20;
        secours.grille = new String[] {
                "############",
                "#@         #",
                "#   o      #",
                "#    .     #",
                "#    +     #",
                "############"
        };

        return secours;
    }
}