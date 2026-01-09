package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    private boolean movesOut() {
        Feld aktuellesFeld = brett.getBrett()[currentRow][currentCol];
        char dir = aktuellesFeld.getDirection();

        if (dir == 'U' && currentRow == 0) return true;
        if (dir == 'D' && currentRow == brett.getDim() - 1) return true;
        if (dir == 'L' && currentCol == 0) return true;
        if (dir == 'R' && currentCol == brett.getDim() - 1) return true;

        return false;
    }

    public void go(int n) {
        for (int i = 0; i < n; i++) {
            Feld aktuellesFeld = brett.getBrett()[currentRow][currentCol];

            // Regel: Bleibe stehen, wenn Feld böse ist
            if (aktuellesFeld.isBoese()) {
                break;
            }

            // Regel: Bleibe stehen, wenn der Zug aus dem Brett führen würde
            if (movesOut()) {
                break;
            }

            // Bewegung ausführen
            char dir = aktuellesFeld.getDirection();
            switch (dir) {
                case 'U': currentRow--; break;
                case 'D': currentRow++; break;
                case 'L': currentCol--; break;
                case 'R': currentCol++; break;
            }
        }
    }

    // Getter und Setter
    public int getCurrentRow() { return currentRow; }
    public void setCurrentRow(int currentRow) { this.currentRow = currentRow; }
    public int getCurrentCol() { return currentCol; }
    public void setCurrentCol(int currentCol) { this.currentCol = currentCol; }
    public Spielbrett getBrett() { return brett; }
    public void setBrett(Spielbrett brett) { this.brett = brett; }
}