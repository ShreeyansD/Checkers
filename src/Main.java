public void main() {
    Board board = new Board();
    boolean isRedTurn = true;

    while (true) {
        board.print();
        String line;
        if (isRedTurn) {
            line = IO.readln("Red's move: ");
        } else {
            line = IO.readln("Black's move: ");
        }
        if (line == null) {
            break;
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

        board.movePiece(move[0], move[1], move[2], move[3]);
        if (jump) {
            board.removePiece((move[0] + move[2]) / 2, (move[1] + move[3]) / 2);
        }

        Piece moved = board.getPiece(move[2], move[3]);
        if (moved.isRed() && move[2] == 0) {
            moved.promote();
        } else if (!moved.isRed() && move[2] == 7) {
            moved.promote();
        }

        isRedTurn = !isRedTurn;
    }

}