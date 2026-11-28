import java.util.ArrayList;

public void main() {
    Board board = new Board();
    boolean isRedTurn = true;
    int[] mustContinue = null;

    while (true) {
        ArrayList<int[]> moves = MoveValidator.getAllLegalMoves(board, isRedTurn);
        boolean mustJump = MoveValidator.hasJump(moves);

        board.print();

        if (moves.isEmpty()) {
            if (isRedTurn) {
                IO.println("Black wins!");
            } else {
                IO.println("Red wins!");
            }
            break;
        }
        
        String line;
        if (isRedTurn) {
            line = IO.readln("Red's move: ");
        } else {
            line = IO.readln("Black's move: ");
        }
        if (line == null) {
            break;
        }
        if (line.equalsIgnoreCase("quit")) {
            break;
        }

        String command = line.trim();
        if (command.startsWith("moves ")) {
            String result = "";
            String square = command.substring(6);
            int[] from = InputParser.parseSquare(square);
            if (from == null) {
                IO.println("Invalid square, use a format like c3.");
                continue;
            }
            for (int[] m : moves) {
                boolean isJump = Math.abs(m[2] - m[0]) == 2;
                if (mustJump && !isJump) {
                    continue;
                }
                if (mustContinue != null && (m[0] != mustContinue[0] || m[1] != mustContinue[1])) {
                    continue;
                }
                if (m[0] == from[0] && m[1] == from[1]) {
                    if (result.isEmpty()) {
                        result += "" + (char) ('a' + m[3]) + (8 - m[2]);
                    } else {
                        result += ", " + (char) ('a' + m[3]) + (8 - m[2]);
                    }
                }
            }
            if (result.isEmpty()) {
                IO.println("No legal moves for that square.");
            } else {
                IO.println(result);
            }
            continue;
        }

        int[] move = InputParser.parseMove(line);

        if (move == null) {
            IO.println("Invalid input, use the format c3 d4.");
            continue;
        } 

        boolean simple = MoveValidator.isValidSimpleMove(board, isRedTurn, move[0], 
                move[1], move[2], move[3]);
        boolean jump = MoveValidator.isValidJump(board, isRedTurn, move[0], move[1], 
                move[2], move[3]);
        
        if (!simple && !jump) {
            IO.println("Illegal move, try again.");
            continue;
        }
        if (mustJump && !jump) {
            IO.println("You must capture.");
            continue;
        }

        if (mustContinue != null && (move[0] != mustContinue[0] || move[1] != mustContinue[1])) {
            IO.println("You must keep jumping with the same piece.");
            continue;
        }

        board.movePiece(move[0], move[1], move[2], move[3]);
        if (jump) {
            board.removePiece((move[0] + move[2]) / 2, (move[1] + move[3]) / 2);
        }

        Piece moved = board.getPiece(move[2], move[3]);
        boolean wasKing = moved.isKing();
        if (moved.isRed() && move[2] == 0) {
            moved.promote();
        } else if (!moved.isRed() && move[2] == 7) {
            moved.promote();
        }
        boolean justPromoted = !wasKing && moved.isKing();
        if (jump && !justPromoted 
                && MoveValidator.canJumpAgain(board, isRedTurn, move[2], move[3])) {
            mustContinue = new int[] {move[2], move[3]};
        } else {
            mustContinue = null;
            isRedTurn = !isRedTurn;
        }

    }

}