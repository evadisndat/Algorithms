package Algorithms;



public class Vinir {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int numberOfPeople = io.getInt(); // number of people
    int numberOfQueries = io.getInt(); // number of queries

        
        int[] parent = new int[numberOfPeople + 1]; // parent array for union-find
        
        int[] groupSize = new int[numberOfPeople + 1]; // size of each group

        
        for (int i = 1; i <= numberOfPeople; i++) { // initialize each person as their own parent
            parent[i] = i; // each person is their own leader
            groupSize[i] = 1; // each group initially has size 1
        }

        for (int q = 0; q < numberOfQueries; q++) { // process each query
            int type = io.getInt(); // type of query (1 for union, 2 for find)

            if (type == 1) { // union operation
                int a = io.getInt(); // person a
                int b = io.getInt();

                int leaderA = find(parent, a); // find leaders of both people
                int leaderB = find(parent, b);

                if (leaderA != leaderB) { // if they have different leaders, union their groups
                    
                    if (groupSize[leaderA] < groupSize[leaderB]) { // union by size
                        int temp = leaderA; // swap to ensure leaderA is the larger group
                        leaderA = leaderB; // now leaderA is the larger group
                        leaderB = temp; // leaderB is the smaller group
                    }
                    parent[leaderB] = leaderA; // make leaderA the parent of leaderB
                    groupSize[leaderA] += groupSize[leaderB]; // update the size of the new group
                }

            } else { 
                int a = io.getInt(); // person a
                int leaderA = find(parent, a); // find leader of person a
                int friendsOfA = groupSize[leaderA] - 1; // number of friends is group size minus one (excluding themselves)
                io.println(friendsOfA); // output the number of friends
            }
        }

        io.flush();
    }

   
    private static int find(int[] parent, int x) { // find the leader of the group containing x
        while (parent[x] != x) { // while x is not its own parent
            x = parent[x]; // move up the tree
        }
        return x;
    }
}

