package Algorithms;

public class bergur {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt();           // Number of tasks
        int[] maxTimes = new int[n];   // Array to store maximum times for each task

        
        for (int i = 0; i < n; i++) { // Read maximum times for each task
            maxTimes[i] = io.getInt(); // Read the maximum time for task i
        }

       
        int[] chosen = new int[n]; // Array to store chosen times for each task

       
        chosen[n - 1] = maxTimes[n - 1]; // The last task's chosen time is its maximum time

       
        for (int i = n - 2; i >= 0; i--) { // Iterate backwards through the tasks
            if (maxTimes[i] < chosen[i + 1]) { // If the current task's max time is less than the next task's chosen time
                chosen[i] = maxTimes[i]; // Choose the current task's max time
            } else { 
                chosen[i] = chosen[i + 1]; // Otherwise, choose the next task's chosen time
            }
        }

        
        int total = 0; //var to store total time
        for (int i = 0; i < n; i++) { //sum up chsen times
            total = total + chosen[i]; // Add chosen time for task i to total
        }

        io.println(total); // Print the total chosen time
        io.close();
    }
}
