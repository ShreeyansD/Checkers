public class Board {
    // grid[row][col]; row 0 is the top of the board (rank 8), and null means empty
    private Piece[][] grid;

    public Board() {
        grid = new Piece[8][8];
        setup();
    }

    public void setup() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                // Pieces only sit on dark squares, where row + col is odd
                if ((row + col) % 2 == 1) {
                    if (row < 3) {
                        grid[row][col] = new Piece(false);
                    } else if (row > 4) {
                        grid[row][col] = new Piece(true);
                    }
                }
            }
        }
    }

    // Every square prints as exactly two characters (symbol + space) so columns line up under header letters
    // Ranks are printed as 8 - row because row 0 is the top
    public void print() {
        IO.println("   a b c d e f g h");
        for (int row = 0; row < grid.length; row++) {
            IO.print(" " + (8-row) + " ");
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] != null) {
                    IO.print(grid[row][col] + " ");
                } else if ((row + col) % 2 == 1) {
                    IO.print(". ");
                } else {
                    IO.print("  ");
                }
            }
            IO.println();
        }
    }

    public Piece getPiece(int row, int col) {
        return grid[row][col];
    }

    public boolean isOnBoard(int row, int col) {
        if (((row >= 0 && row < 8) && (col >= 0 && col < 8))) {
            return true;
        }
        return false;
    }

    // MoveValidator already checks validity, so this one doesn't when moving pieces
    // Copying is done before origin is cleared, because clearing first would lose the piece
    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        grid[toRow][toCol] = grid[fromRow][fromCol];
        grid[fromRow][fromCol] = null;
    }

    public void removePiece(int row, int col) {
        grid[row][col] = null;
    }

}