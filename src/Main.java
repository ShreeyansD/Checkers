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
        int[] move = InputParser.parseMove(line);

        if (move == null) {
            IO.println("Invalid input, use the format c3 d4.");
            continue;
        } 
        if (!MoveValidator.isValidSimpleMove(board, isRedTurn, move[0], move[1], 
            move[2], move[3])) {
            IO.println("Illegal move, try again.");
            continue;
        }

        board.movePiece(move[0], move[1], move[2], move[3]);
        isRedTurn = !isRedTurn;
    }

}