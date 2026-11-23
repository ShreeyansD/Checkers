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

        int rowChange = toRow - fromRow;
        if (piece.isKing()) {
            if (Math.abs(rowChange) != 2) {
                return false;
            }
        } else if (piece.isRed()) {
            if (rowChange != -2) {
                return false;
            };
        } else {
            if (rowChange != 2) {
                return false;
            }
        }

        int midRow = (fromRow + toRow) / 2;
        int midCol = (fromCol + toCol) / 2;
        Piece middle = board.getPiece(midRow, midCol);
        if (middle != null && middle.isRed() != piece.isRed()) {
            return true;
        }
        return false;
    }
}
