
public class Problem3 {
    static int n = 4;
    static int[] board = new int[n];
    static boolean[] col = new boolean[n];
    static boolean[] diag1 = new boolean[2 * n - 1];
    static boolean[] diag2 = new boolean[2 * n - 1];

    static boolean solve(int row) {
        if (row == n)
            return true;

        for (int c = 0; c < n; c++) {
            int d1 = row - c + n - 1;
            int d2 = row + c;

            if (!col[c] && !diag1[d1] && !diag2[d2]) {
                board[row] = c;
                col[c] = true;
                diag1[d1] = true;
                diag2[d2] = true;

                if (solve(row + 1))
                    return true;

                col[c] = false;
                diag1[d1] = false;
                diag2[d2] = false;
            }
        }

        return false;
    }

    static void display() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i] == j)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        if (solve(0))
            display();
        else
            System.out.println("No solution");
    }
}
