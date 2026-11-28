import java.util.ArrayList;

public void main() {
    Board board = new Board();
    boolean isRedTurn = true;
    // Square of the piece that has to keep jumping, or null when no chain is active
    int[] mustContinue = null;

    while (true) {
        // Recomputed every turn as the board changes
        ArrayList<int[]> moves = MoveValidator.getAllLegalMoves(board, isRedTurn);
        boolean mustJump = MoveValidator.hasJump(moves);

        board.print();

        // Checked at the top of the turn so the empty list belongs to the player about to move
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
        // readln returns null if input ends, so exit instead of crashing later
        if (line == null) {
            break;
        }
        if (line.equalsIgnoreCase("quit")) {
            break;
        }

        // Handled before parseMove because "moves c3" isn't a move and would be rejected
        // Uses continue so looking at legal moves doesn't change whose turn it is
        String command = line.trim();

        if (command.equalsIgnoreCase("draw")) {
            String opponent;
            if (isRedTurn) {
                opponent = "Black";
            } else {
                opponent = "Red";
            }

            String reply = IO.readln(opponent + ", accept the draw? (accept/decline): ");

            // Anything other than "accept" counts as a decline so a typo can't end the game
            // The null check comes first because readln returns null if input ends
            if (reply != null && reply.equalsIgnoreCase("accept")) {
                IO.println("Draw agreed. Game over.");
                break;
            }
            IO.println("Draw declined.");
            continue;
        }
        if (command.startsWith("moves ")) {
            String result = "";
            String square = command.substring(6);
            int[] from = InputParser.parseSquare(square);
            if (from == null) {
                IO.println("Invalid square, use a format like c3.");
                continue;
            }
            for (int[] m : moves) {
                // Skips moves the game would reject anyway
                boolean isJump = Math.abs(m[2] - m[0]) == 2;
                if (mustJump && !isJump) {
                    continue;
                }
                if (mustContinue != null && (m[0] != mustContinue[0] || m[1] != mustContinue[1])) {
                    continue;
                }
                // Only moves that start on the square the player asked about
                if (m[0] == from[0] && m[1] == from[1]) {
                    // Converts destination from array numbers back to board notation
                    // Leading "" makes + join text so char + int don't add as numbers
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
        // Forced capture: if a capture exists anywhere, a non-capture move is illegal
        if (mustJump && !jump) {
            IO.println("You must capture.");
            continue;
        }

        // During a chain, only the piece that just jumped can move
        // || is used because a different row OR a different column means it's a different piece
        if (mustContinue != null && (move[0] != mustContinue[0] || move[1] != mustContinue[1])) {
            IO.println("You must keep jumping with the same piece.");
            continue;
        }

        board.movePiece(move[0], move[1], move[2], move[3]);
        if (jump) {
            board.removePiece((move[0] + move[2]) / 2, (move[1] + move[3]) / 2);
        }

        Piece moved = board.getPiece(move[2], move[3]);
        // Saved before promoting to tell a new king apart from an existing one
        boolean wasKing = moved.isKing();
        if (moved.isRed() && move[2] == 0) {
            moved.promote();
        } else if (!moved.isRed() && move[2] == 7) {
            moved.promote();
        }
        boolean justPromoted = !wasKing && moved.isKing();
        // A piece that becomes a king mid-chain ends its turn
        // Otherwise, a jump that can be followed by another keeps the turn with the same player
        if (jump && !justPromoted 
                && MoveValidator.canJumpAgain(board, isRedTurn, move[2], move[3])) {
            mustContinue = new int[] {move[2], move[3]};
        } else {
            mustContinue = null;
            isRedTurn = !isRedTurn;
        }

    }

}