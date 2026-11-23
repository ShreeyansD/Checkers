public class MoveValidator {
    public static boolean isValidSimpleMove(Board board, boolean isRedTurn, int fromRow, 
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

        if (Math.abs(toCol - fromCol) != 1) {
            return false;
        }

        int rowChange = toRow - fromRow;
        if (piece.isRed()) {
            return rowChange == -1;
        } else {
            return rowChange == 1;
        }
    }
}
