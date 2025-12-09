package Algorithms;



public class Toggi {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

            int seconds = io.getInt();    // Read the number of seconds

        int n = 0;                     // Initialize n to 0
        while (true) { 
            double time;                
            if (n <= 1) { // Handle small n values
                time = 0.0;           // log(1) = 0, log(0) is undefined
            } else {
                
                time = (n * (Math.log(n) / Math.log(10.0))) / 1_000_000.0; // Calculate time in seconds
            }

                if (time > seconds) { // If the calculated time exceeds the given seconds
                break;                 
            }

            n++;          // Increment n            
        }

            io.println(n - 1);    // Print the largest n that fits within the time limit         
        io.flush();
    }
}

