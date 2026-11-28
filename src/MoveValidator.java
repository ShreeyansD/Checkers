import java.util.ArrayList;

public class MoveValidator {
    // Checks one non-capturing move
    public static boolean isValidSimpleMove(Board board, boolean isRedTurn, int fromRow, 
        int fromCol, int toRow, int toCol) {
        
        // Bounds are first so getPiece is not called on an off-board square
        if (!board.isOnBoard(fromRow, fromCol) || !board.isOnBoard(toRow, toCol)) {
            return false;
        }

        // Null check has to come before isRed() or an empty square would crash
        Piece piece = board.getPiece(fromRow, fromCol);
        if (piece == null || piece.isRed() != isRedTurn) {
            return false;
        }

        if (board.getPiece(toRow, toCol) != null) {
            return false;
        }

        if (Math.abs(toCol - fromCol) != 1) {
            return false;
        }

        // Red moves up the array, black moves down, kings go either way
        int rowChange = toRow - fromRow;
        if (piece.isKing()) {
            if (Math.abs(rowChange) == 1) {
                return true;
            }
            return false;
        }
        if (piece.isRed()) {
            return rowChange == -1;
        } else {
            return rowChange == 1;
        }
    }
    // Checks one specific jump
    // Passes same checks as simple move plus square jumped over has to have opponent's piece
    public static boolean isValidJump(Board board, boolean isRedTurn, int fromRow,
        int fromCol, int toRow, int toCol) {
            
        if (!board.isOnBoard(fromRow, fromCol) || !board.isOnBoard(toRow, toCol)) {
            return false;
        }

        Piece piece = board.getPiece(fromRow, fromCol);
        if (piece == null || piece.isRed() != isRedTurn) {
            return false;
        }

        if (board.getPiece(toRow, toCol) != null) {
            return false;
        }

        if (Math.abs(toCol - fromCol) != 2) {
            return false;
        }

        // Row check is a guard because middle-piece check still has to run
        int rowChange = toRow - fromRow;
        if (piece.isKing()) {
            if (Math.abs(rowChange) != 2) {
                return false;
            }
        } else if (piece.isRed()) {
            if (rowChange != -2) {
                return false;
            }
        } else {
            if (rowChange != 2) {
                return false;
            }
        }

        // The square being jumped is midpoint of start and end squares
        int midRow = (fromRow + toRow) / 2;
        int midCol = (fromCol + toCol) / 2;
        Piece middle = board.getPiece(midRow, midCol);
        if (middle != null && middle.isRed() != piece.isRed()) {
            return true;
        }
        return false;
    }

    // Reuses validator above to get all legal moves for a player
    // Each move is {fromRow, fromCol, toRow, toCol}
    // This list is used for forced captures, win detection, and move highlighting
    public static ArrayList<int[]> getAllLegalMoves(Board board, boolean isRedTurn) {
        ArrayList<int[]> moves = new ArrayList<>();
        int[][] directions = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board.getPiece(row, col);
                if (piece  == null) {
                    continue;
                }
                if (piece.isRed() != isRedTurn) {
                    continue;
                }
                // Loop over directions to only have two if statements instead of eight
                // Validators reject wrong-direction moves for non-kings, so all four directions 
                // can be tried for every piece
                for (int[] d : directions) {
                    if (isValidSimpleMove(board, isRedTurn, row, col, row + d[0], col + d[1])) {
                        moves.add(new int[] {row, col, row + d[0], col + d[1]});
                    }
                    if (isValidJump(board, isRedTurn, row, col, row + (2 * d[0]), col + (2 * d[1]))) {
                        moves.add(new int[] {row, col, row + (2 * d[0]), col + (2 * d[1])});
                    }
                }
            }
        }
        return moves;
    }

    // Every entry already passed isValidJump, so a row change of 2 is enough to tell jump from single move
    public static boolean hasJump(ArrayList<int[]> moves) {
        for (int[] m : moves) {
            if (Math.abs(m[2] - m[0]) == 2) {
                return true;
            }
        }
        return false;
    }

    // Checks if a piece can jump
    // Used for multi-jump chains in Main after a jump to decide if the chain should continue
    public static boolean canJumpAgain(Board board, boolean isRedTurn, int row, int col) {
        int[][] directions = {{-2, -2}, {-2, 2}, {2, -2}, {2, 2}};
        for (int[] d : directions) {
            if (isValidJump(board, isRedTurn, row, col, row + d[0], col + d[1])) {
                return true;
            }
        }
        return false;
    }
}
