class Solution {
    public void solveSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] columns = new int[9];
        int[] boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;
                int bit = 1 << (board[r][c] - '1');
                rows[r] |= bit;
                columns[c] |= bit;
                boxes[box(r, c)] |= bit;
            }
        }
        solve(board, rows, columns, boxes);
    }

    private int box(int r, int c) {
        return (r / 3) * 3 + c / 3;
    }

    private boolean solve(char[][] board, int[] rows, int[] columns, int[] boxes) {
        int row = -1;
        int column = -1;
        int choices = 0;
        int fewest = 10;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') continue;
                int available = 511 & ~(rows[r] | columns[c] | boxes[box(r, c)]);
                int count = Integer.bitCount(available);
                if (count == 0) return false;
                if (count < fewest) {
                    row = r;
                    column = c;
                    choices = available;
                    fewest = count;
                }
            }
        }
        if (row == -1) return true;
        int boxIndex = box(row, column);
        while (choices != 0) {
            int bit = Integer.lowestOneBit(choices);
            choices ^= bit;
            board[row][column] = (char) ('1' + Integer.numberOfTrailingZeros(bit));
            rows[row] |= bit;
            columns[column] |= bit;
            boxes[boxIndex] |= bit;
            if (solve(board, rows, columns, boxes)) return true;
            rows[row] ^= bit;
            columns[column] ^= bit;
            boxes[boxIndex] ^= bit;
        }
        board[row][column] = '.';
        return false;
    }
}