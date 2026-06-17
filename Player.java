public class Player {
    private int x, y;
    private int energie;
    private int bombes;

    public Player(int startX, int startY, int energieInitiale) {
        this.x = startX;
        this.y = startY;
        this.energie = energieInitiale;
        this.bombes = 0;
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getEnergie() {
        return energie;
    }

    public int getBombes() {
        return bombes;
    }

    // Déplacement
    public void deplacer(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void consommeEnergie(int cout) {
        energie -= cout;
    }

    public void ajouteEnergie(int quantite) {
        energie += quantite;
    }

    public void ajouteBombe() {
        bombes++;
    }

    public boolean estVivant() {
        return energie > 0;
    }
}