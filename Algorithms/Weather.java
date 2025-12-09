package Algorithms;

public class Weather {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in,System.out);

        int rows = io.getInt(); // number of rows
        int cols = io.getInt();

        int[][] grid = new int[rows][cols]; //grid


        for (int i = 0; i < rows; i++) { // Read the grid values
            for (int j = 0; j < cols; j++) { // Read each value in the row
                grid[i][j] = io.getInt(); // Store the value in the grid
            }
        }

        boolean hasLow = false; // Flag to indicate if a low point is found

        
        for (int i = 1; i < rows - 1; i++) { // Iterate through the grid, excluding the borders
            for (int j = 1; j < cols - 1; j++) { // Check each cell in the grid
                int center = grid[i][j]; // Current cell value
                int up = grid[i - 1][j]; // Value above
                int down = grid[i + 1][j]; // Value below
                int left = grid[i][j - 1]; // Value to the left
                int right = grid[i][j + 1];

                if (center < up && center < down && center < left && center < right) { // Check if the current cell is lower than all its neighbors
                    hasLow = true; // Found a low point
                }
            }
        }

        if (hasLow) { // If a low point was found
            io.println("Jebb");
        } else {
            io.println("Neibb");
        }

        io.flush();
    }
}

