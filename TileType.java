public enum TileType {
    WALL('#'),
    EMPTY(' '),
    PLAYER('@'),
    TARGET('.'),
    LIGHT('o'),
    SLIDING('0'),
    ENERGY_BLOCK('*'),
    FIXED('X'),
    ENERGY('+'),
    EXPLOSIVE('E');

    private final char symbol;

    TileType(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public static TileType fromChar(char c) {
        return switch (c) {
            case '#' -> WALL;
            case '@' -> PLAYER;
            case ' ' -> EMPTY;
            case '.' -> TARGET;
            case 'o' -> LIGHT;
            case '0' -> SLIDING;
            case '*' -> ENERGY_BLOCK;
            case 'X' -> FIXED;
            case '+' -> ENERGY;
            case 'E' -> EXPLOSIVE;
            default -> EMPTY;
        };
    }
}