/**
 * Gère la grille de jeu.
 */
public class Grid {
    private TileType[][] cases;
    private Player joueur;

    public Grid(Level niveau) {
        int hauteur = niveau.grille.length;
        int largeur = niveau.grille[0].length();

        // Initialise le tableau
        cases = new TileType[hauteur][largeur];
        int joueurX = -1, joueurY = -1;

        // Remplit la grille
        for (int i = 0; i < hauteur; i++) {
            String ligne = niveau.grille[i];
            for (int j = 0; j < largeur; j++) {
                char c = ligne.charAt(j);
                cases[i][j] = TileType.fromChar(c);

                if (c == '@') {
                    joueurX = i;
                    joueurY = j;
                    cases[i][j] = TileType.EMPTY; // la case devient vide
                }
            }
        }

        // Crée le joueur
        if (joueurX == -1) {
            throw new RuntimeException("Pas de joueur (@) dans le niveau !");
        }

        joueur = new Player(joueurX, joueurY, niveau.energieInitiale);
    }

    /**
     * Vérifie si le joueur peut se déplacer.
     */
    public boolean peutDeplacer(int dx, int dy) {
        int newX = joueur.getX() + dx;
        int newY = joueur.getY() + dy;

        // Vérifie les limites
        if (newX < 0 || newX >= cases.length || newY < 0 || newY >= cases[0].length) {
            return false;
        }

        // Vérifie le type de case
        TileType caseCible = cases[newX][newY];

        switch (caseCible) {
            case WALL:
                return false;
            case EMPTY:
            case TARGET:
            case ENERGY:
            case EXPLOSIVE:
                return true;
            default:
                // Pour l'instant, on ne peut pas pousser les blocs
                System.out.println("⚠️  Bloc non poussable pour l'instant");
                return false;
        }
    }

    /**
     * Déplace le joueur.
     */
    public void deplacerJoueur(int dx, int dy) {
        if (!peutDeplacer(dx, dy)) {
            System.out.println("❌ Déplacement impossible !");
            return;
        }

        int newX = joueur.getX() + dx;
        int newY = joueur.getY() + dy;

        // Déplace le joueur
        joueur.deplacer(dx, dy);

        // Consomme de l'énergie
        joueur.consommeEnergie(1);

        // Ramasse un objet si présent
        TileType objet = cases[newX][newY];
        if (objet == TileType.ENERGY) {
            joueur.ajouteEnergie(5);
            cases[newX][newY] = TileType.EMPTY;
            System.out.println("⚡ +5 énergie !");
        } else if (objet == TileType.EXPLOSIVE) {
            joueur.ajouteBombe();
            cases[newX][newY] = TileType.EMPTY;
            System.out.println("💣 Bombe ramassée !");
        }
    }

    /**
     * Affiche la grille.
     */
    public void afficher() {
        System.out.println(); // ligne vide

        for (int i = 0; i < cases.length; i++) {
            for (int j = 0; j < cases[i].length; j++) {
                if (i == joueur.getX() && j == joueur.getY()) {
                    System.out.print('@'); // joueur
                } else {
                    System.out.print(cases[i][j].getSymbol());
                }
            }
            System.out.println();
        }
    }

    public Player getJoueur() {
        return joueur;
    }
}