package Algorithms;
public class atli {
    public static void main(String[] args) { // Main method
     
        Kattio io = new Kattio(System.in, System.out); // Initialize Kattio for input and output

        String line = "";
        
        if (io.hasMoreTokens()) { // Check if there is input
            line = io.getWord(); // Read the input line
        }

        
        if (line.equals("a")) { // Compare the input line with "a"
            io.println("b"); // Print "b" if they are equal
        } else {
            io.println("a"); // Print "a" if they are not equal
        }

        
        io.close(); // Close the Kattio instance
    }
}
//