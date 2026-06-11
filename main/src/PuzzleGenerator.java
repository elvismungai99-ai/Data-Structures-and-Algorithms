
import java.util.*;
import java.io.*;

public class PuzzleGenerator {

    private final int N; // grid dimension where N fills the NXN board
    private final int[][] grid; // working grid though not yet assigned
    private int solutionCount; // tracks number of solutions complete during solving


    // constructor which creates a blank grid for solving or generation
    public PuzzleGenerator(int n) {
        if (n < 1) throw new IllegalArgumentException("Grid size must be at least 1.");
        this.N = n;
        this.grid = new int[n][n];
    }

    //this counts the number of solutions for the current grid state
    public int solve(int limit) {
        solutionCount = 0;
        backtrack(limit);
        return solutionCount;
    }

    private void backtrack(int limit) {
        if (solutionCount >= limit) return;
        int[] cell = findBestCell();
        if (cell == null) {
            solutionCount++;
            return;
        }
        int row = cell[0], col = cell[1];
        for (int val : getValidMoves(row, col)) {
            grid[row][col] = val;
            backtrack(limit);
            grid[row][col] = 0;
            if (solutionCount >= limit) return;
        }
    }

    //retund\s the first solution
    public int[][] getSolution() {
        int[][] saved = getGrid();
        int[][] solvedGrid = null;
        solutionCount = 0;
        solvedGrid = findOneSolution();

        for (int r = 0; r < N; r++) grid[r] = Arrays.copyOf(saved[r], N);
        return solvedGrid;
    }

    private int[][] findOneSolution() {
        int[] cell = findBestCell();
        if (cell == null) return getGrid();
        int row = cell[0], col = cell[1];
        for (int val : getValidMoves(row, col)) {
            grid[row][col] = val;
            int[][] result = findOneSolution();
            if (result != null) return result;
            grid[row][col] = 0;
        }
        return null;
    }


    // generating a puzzle with exactly pre-filled cells
    public void generate(int clues) {
        if (clues < 0 || clues > N * N) throw new IllegalArgumentException("clues cannot be between 0 and " + (N * N));

        // building  a complete, randomly filled latin square
        fillFullyRandom();

        // collecting and shuffling all cell coordinates
        List<int[]> positions = allGridPositions();
        Collections.shuffle(positions);

        // remove cells while preserving the unique solution
        for (int[] pos : positions) {
            if (countFilledCells() <= clues) break; // target reached; stop

            int row = pos[0];
            int col = pos[1];
            int backup = grid[row][col];

            grid[row][col] = 0; // tentatively remove the number

            // puzzle having more than one solution, put the number back
            if (solve(2) > 1)
                grid[row][col] = backup;
        }
    }

    // cell helpers
    private int[] findBestCell() {
        int minChoices = N + 1;
        int[] bestCell = null;
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                if (grid[row][col] != 0) continue;
                int options = countLegalMoves(row, col);
                if (options == 0) return new int[]{row, col};
                if (options < minChoices) {
                    minChoices = options;
                    bestCell = new int[]{row, col};
                }

            }
        }
        return bestCell;
    }

    private List<Integer> getValidMoves(int row, int col) {
        boolean[] used = new boolean[N + 1];
        for (int c = 0; c < N; c++) used[grid[row][c]] = true;
        for (int r = 0; r < N; r++) used[grid[r][col]] = true;
        List<Integer> moves = new ArrayList<>();
        for (int val = 1; val <= N; val++) if (!used[val]) moves.add(val);
        return moves;
    }

    private int countLegalMoves(int row, int col) {
        boolean[] used = new boolean[N + 1];
        for (int c = 0; c < N; c++) used[grid[row][c]] = true;
        for (int r = 0; r < N; r++) used[grid[r][col]] = true;
        int count = 0;
        for (int val = 1; val <= N; val++) if (!used[val]) count++;
        return count;
    }

    private void fillFullyRandom() {
        for (int[] row : grid) Arrays.fill(row, 0);
        fillRandom();
    }

    private boolean fillRandom() {
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                if (grid[row][col] == 0) {
                    List<Integer> moves = getValidMoves(row, col);
                    Collections.shuffle(moves);
                    for (int val : moves) {
                        grid[row][col] = val;
                        if (fillRandom()) return true;
                        grid[row][col] = 0;
                    }
                    return false;
                }
            }
        }
        return true;
    }



    // returns a copy of the current grid
    public int[][] getGrid() {
        int[][] copy = new int[N][N];
        for (int r = 0; r < N; r++) {
            copy[r] = Arrays.copyOf(grid[r], N);
        }
        return copy;
    }

    public void loadGrid(int[][] src) {
        for (int r = 0; r < N; r++) grid[r] = Arrays.copyOf(src[r], N);
    }


    // printing the gid to standard output in a readable format
    public void printGrid() {
        System.out.println("  " + "+---".repeat(N) + "+");
        for (int r = 0; r < N; r++) {
            System.out.print("  |");
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 0) System.out.print(" . |");
                else System.out.printf("%3d", grid[r][c]);

            }
            System.out.println();
            System.out.println("  " + "+---".repeat(N) + "+");
        }
    }

    public static void printGridStatic(int[][] g) {
        int n = g.length;
        System.out.println("  " + "+---".repeat(n) + "+");
        for (int r = 0; r < n; r++) {
            System.out.print("  |");
            for (int c = 0; c < n; c++) {
                if (g[r][c] == 0) System.out.print(" . |");
                else System.out.printf(" %d |", g[r][c]);
            }
            System.out.println();
            System.out.println("  " + "+---".repeat(n) + "+");
        }
    }



    private List<int[]> allGridPositions() {
        List<int[]> positions = new ArrayList<>(N * N);
        for (int r = 0; r < N; r++)
            for (int c = 0; c < N; c++)
                positions.add(new int[]{r, c});
        return positions;
    }


    // returns the number of cells that are currently filled
    private int countFilledCells() {
        int count = 0;
        for (int[] row : grid) {
            for (int val : row) {
                if (val != 0) count++;
            }
        }
        return count;
    }

    public static int[][] readFromFile(String path) throws IOException{
        List<int[]> rows = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(path))){
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] tokens = line.split("[\\s,]+");
                int[] row = new int[tokens.length];
                for (int i = 0; i < tokens.length; i++){
                    String t = tokens[i].trim();
                    row[i] = (t.equals(".") || t.equals("_")) ? 0 : Integer.parseInt(t);

                }
                rows.add(row);
            }
        }
        int n = rows.size();
        int[][] grid = new int[n][n];
        for (int r = 0; r< n; r++) {
            if (rows.get(r).length != n)
                throw new IOException("Row" + r + "has" + rows.get(r).length + " columns; expected " + n);
            grid[r] = rows.get(r);
        }
        return grid;
    }

    public static void playInteractive(Scanner sc, int[][] puzzle, int[][] solution, int n){
        int[][] userGrid = new int[n][n];
        for (int r = 0; r <n; r++) userGrid[r] = Arrays.copyOf(puzzle[r],n);

        System.out.println("\n enter moves as: row col value");

        while (true) {
            boolean complete = true;
            outer:
            for (int r = 0;r<n;r++)
                for (int c=0;c<n;c++)
                    if (userGrid[r][c] == 0) {
                        complete = false; break outer;
                    }
            if (complete){
                System.out.println("\n puzzle solved! well done");
                break;
            }

            printGridStatic(userGrid);
            System.out.print("your move (row col value) or 0 to quit: ");
            String input = sc.nextLine().trim();

            if (input.equals("0")){
                System.out.println("\n showing the solution: ");
                printGridStatic(solution);
                break;
            }
            String[] parts = input.split("\\s+");
            int row, col, val;
            try {
                row = Integer.parseInt(parts[0]) - 1;
                col = Integer.parseInt(parts[1]) - 1;
                val = Integer.parseInt(parts[2]);
            }catch (NumberFormatException e) {
                System.out.println("Numbers only please. ");
                continue;
            }
            if (row<0 || row>=n || col<0 || col >=n){
                System.out.println("rows and colums must be between 1 and "+ n);
                continue;
            }
            if (val<1 || val>n){
                System.out.println("values must be between 1 and "+n);
                continue;
            }
            if (puzzle[row][col] !=0){
                System.out.println("you cant change that cell it is a clue");
                continue;
            }
            if (solution[row][col] == val) {
                userGrid[row][col] = val;
                System.out.println("correct!");
            }else{
                System.out.println("incorrect try again");
            }
        }
    }


    // main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║     Latin Square Puzzles     ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Create a puzzle to solve ║");
        System.out.println("║  2. Load puzzle from file    ║");
        System.out.println("║  3. Generate & show solution ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("\n  Choose an option (1-3): ");

        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1": {
                int n = promptInt(sc, "  Enter grid size (e.g. 5 for 5×5): ", 1, 20);
                int maxClues = n * n;
                int clues = promptInt(sc, "  Enter number of clues to show (1–" + maxClues + "): ", 1, maxClues);

                PuzzleGenerator pg = new PuzzleGenerator(n);
                pg.generate(clues);

                int[][] puzzle = pg.getGrid();
                int[][] solution = pg.getSolution();

                System.out.println("\n  ── Your Puzzle ──");
                printGridStatic(puzzle);

                playInteractive(sc, puzzle, solution, n);
                break;
            }

            case "2": {
                System.out.print("  Enter path to puzzle file (.txt): ");
                String path = sc.nextLine().trim();

                int[][] puzzle;
                try {
                    puzzle = readFromFile(path);
                } catch (IOException e) {
                    System.out.println("  ✗ Could not read file: " + e.getMessage());
                    break;
                }
                int n = puzzle.length;
                PuzzleGenerator pg = new PuzzleGenerator(n);
                pg.loadGrid(puzzle);

                int solutions = pg.solve(2);
                if (solutions == 0) {
                    System.out.println("  ✗ The puzzle has no solution.");
                    break;
                }
                if (solutions > 1) {
                    System.out.println("  Warning: puzzle has multiple solutions. Using the first one found.");
                }
                int[][] solution = pg.getSolution();

                System.out.println("\n  ── Loaded Puzzle ──");
                printGridStatic(puzzle);

                playInteractive(sc, puzzle, solution, n);
                break;
            }

            case "3": {
                int n = promptInt(sc, "  Enter grid size (e.g. 5 for 5×5): ", 1, 20);
                int maxClues = n * n;
                int clues = promptInt(sc, "  Enter number of clues to show (1–" + maxClues + "): ", 1, maxClues);

                PuzzleGenerator pg = new PuzzleGenerator(n);
                pg.generate(clues);

                int[][] puzzle = pg.getGrid();
                int[][] solution = pg.getSolution();

                System.out.println("\n  ── Generated Puzzle ──");
                printGridStatic(puzzle);

                System.out.println("\n  ── Solution ──");
                printGridStatic(solution);

                int count = pg.solve(2);
                System.out.println("  Solutions found (capped at 2): " + count);
                if (count == 1) System.out.println("  ✓ Unique solution – valid puzzle.");
                else if (count == 0) System.out.println("  ✗ No solution found.");
                else System.out.println("  Multiple solutions exist.");
                break;
            }
            default:
                System.out.println("  ✗ Invalid option. Please run the program again and choose 1, 2, or 3.");
        }
        sc.close();
    }

    private static int promptInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val >= min && val <= max) return val;
                System.out.println("  ✗ Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Invalid number. Try again.");
            }
        }
    }
}



