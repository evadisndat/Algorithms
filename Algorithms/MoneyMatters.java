package Algorithms;



public class MoneyMatters {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int numberOfPeople = io.getInt(); // Number of people
        int numberOfFriendships = io.getInt();

        int[] balance = new int[numberOfPeople]; // Array to store each person's balance
        for (int i = 0; i < numberOfPeople; i++) { // Read each person's balance
            balance[i] = io.getInt(); // Positive for credit, negative for debt
        }

        
        int[] parent = new int[numberOfPeople]; // Union-Find parent array
        for (int i = 0; i < numberOfPeople; i++) { // Initialize each person as their own parent
            parent[i] = i; // Each person is their own leader
        }

      
        for (int i = 0; i < numberOfFriendships; i++) {// Read each friendship
            int a = io.getInt(); // Person a
            int b = io.getInt();
            int leaderA = find(parent, a); // Find leaders of both people
            int leaderB = find(parent, b);
            if (leaderA != leaderB) { // If they have different leaders, union their groups
                parent[leaderB] = leaderA;  // Make leaderA the parent of leaderB
            }
        }

        
        long[] groupSum = new long[numberOfPeople]; // Array to store sum of balances for each group
        for (int i = 0; i < numberOfPeople; i++) { // Calculate the sum of balances for each group
            int leader = find(parent, i); // Find the leader of person i
            groupSum[leader] += balance[i]; // Add person's balance to their group's sum
        }

        
        boolean possible = true; // Flag to check if it's possible to settle all debts
        for (int i = 0; i < numberOfPeople; i++) { // Check each group
            if (parent[i] == i && groupSum[i] != 0) { // If this person is a leader and their group's sum is not zero
                possible = false; // Not possible to settle debts
                break; // No need to check further
            }
        }

        if (possible) { // If all groups can settle their debts
            io.println("POSSIBLE");
        } else {
            io.println("IMPOSSIBLE");
        }

        io.flush();
    }

    private static int find(int[] parent, int x) { // Find the leader of the group containing x
        while (parent[x] != x) { // While x is not its own parent
            x = parent[x]; // Move up to the parent
        }
        return x;
    }
}





