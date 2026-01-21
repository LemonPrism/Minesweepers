import java.util.Random;
import java.util.Scanner;

public class mines {

    public static void main(String[] args) {

        int rows = 10;
        int cols = 10;
        int mines = 10;

        int[][] grid = createGrid(rows, cols, mines);
        boolean[][] revealed = new boolean[rows][cols];

        Scanner sc = new Scanner(System.in);
        boolean gameOver = false;
        boolean win = false;

        while (gameOver == false && win == false) {

            drawField(grid, revealed);

            System.out.print("Enter the row and col that you want to reveal (row,col): ");
            String coor = sc.next();

            int r = Integer.parseInt(coor.substring(0, 1));
            int c = Integer.parseInt(coor.substring(2, 3));

            if (r >= 0 && r < rows && c >= 0 && c < cols) {

                if (revealed[r][c] == false) {

                    revealed[r][c] = true;

                    if (grid[r][c] == 0) {
                        revealZeros(grid, revealed, r, c);
                    }

                    if (grid[r][c] == -1) {
                        gameOver = true;
                    }
                }
            } else {
                System.out.println("Invalid");
            }

            if (checkWin(grid, revealed, mines)) {
                win = true;
            }
        }

        drawField(grid, revealAll(rows, cols));

        if (win) {
            System.out.println("You Win!");
        } else {
            System.out.println("Game Over");
        }

        sc.close();
    }

    public static int[][] createGrid(int n, int m, int mines) {
        int[][] grid = new int[n][m];
        Random rand = new Random();

        int placed = 0;
        while (placed < mines) {
            int r = rand.nextInt(n);
            int c = rand.nextInt(m);

            if (grid[r][c] != -1) {
                grid[r][c] = -1;
                placed++;
            }
        }

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (grid[r][c] != -1) {
                    grid[r][c] = countBombs(grid, r, c);
                }
            }
        }

        return grid;
    }

    public static int countBombs(int[][] grid, int r, int c) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {

                if (dr == 0 && dc == 0) continue;

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < grid.length &&
                    nc >= 0 && nc < grid[0].length &&
                    grid[nr][nc] == -1) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void revealZeros(int[][] grid, boolean[][] revealed, int r, int c) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < grid.length &&
                    nc >= 0 && nc < grid[0].length) {

                    if (revealed[nr][nc] == false) {
                        revealed[nr][nc] = true;

                        if (grid[nr][nc] == 0) {
                            revealZeros(grid, revealed, nr, nc);
                        }
                    }
                }
            }
        }
    }

    public static boolean checkWin(int[][] grid, boolean[][] revealed, int mines) {
        int revealedCount = 0;
        int tCells = grid.length * grid[0].length;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (revealed[r][c] && grid[r][c] != -1) {
                    revealedCount++;
                }
            }
        }

        return revealedCount == tCells - mines;
    }

    public static void drawField(int[][] grid, boolean[][] revealed) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (revealed[r][c]) {
                    if (grid[r][c] == -1) {
                        System.out.print(" B");
                    } else {
                        System.out.print(" " + grid[r][c]);
                    }
                } else {
                    System.out.print(" ?");
                }
            }
            System.out.println();
        }
    }

    public static boolean[][] revealAll(int r, int c) {
        boolean[][] all = new boolean[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                all[i][j] = true;
            }
        }
        return all;
    }
}
