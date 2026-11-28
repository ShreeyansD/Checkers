public class Piece {
    private boolean isRed;
    private boolean isKing;

    // A piece doesn't store its own position because the Board's grid already tracks that
    public Piece(boolean isRed) {
        this.isRed = isRed;
        this.isKing = false;
    }

    public boolean isRed() {
        return isRed;
    }

    public boolean isKing() {
        return isKing;
    }

    public void promote() {
        isKing = true;
    }

    // Lowercase is a regular piece, uppercase is a king
    @Override
    public String toString() {
        if (isRed) {
            if (isKing) {
                return "R";
            } else {
                return "r";
            }
        } else {
            if (isKing) {
                return "B";
            } else {
                return "b";
            }
        }
    }
}