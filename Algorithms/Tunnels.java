package Algorithms;
import java.io.*;
import java.util.*;





public class Tunnels {
    public static void main(String[] args) throws IOException {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt(); //n number of planets
        int m = io.getInt(); //m number of tunnels
        int aliceStart = io.getInt(); //planet that Alice starts art
        int bobStart = io.getInt(); //planet where bob starts


      //adjancy matrix adj[u][v] == true þyðir að það sé leið milli u og v

        boolean[][] adj = new boolean[n][n];
        //read the tunnels and fill in the matrix on boths sides using undirected graphs
      for (int i=0; i < m; i++) {
        int a = io.getInt();
        int b = io.getInt();
        adj[a][b] = true;
        adj[b][a] = true;
    
    }
      int[]distAlice = new int[n];
      Arrays.fill(distAlice,-1); //-1 means she has not been there yet

      int[] queueA = new int[n];
      int headA = 0;
      int tailA = 0;

      queueA[tailA++] = aliceStart;
      distAlice[aliceStart] = 0;

      while (headA< tailA) {
        int current = queueA[headA++];

        for(int neighbour=0; neighbour< n; neighbour++) {
            if (adj[current][neighbour]) {
                if (distAlice[neighbour] == -1) {
                    distAlice[neighbour] = distAlice[current]+1;
                    queueA[tailA++] = neighbour;
    }
}

}
}

 
      int[]distBob = new int[n];
      Arrays.fill(distBob,-1); 

      int[] queueB = new int[n];
      int headB = 0;
      int tailB = 0;

      queueB[tailB++] = bobStart;
      distBob[bobStart] = 0;

      while (headB< tailB) {
        int current = queueB[headB++];

        for(int neighbour=0; neighbour< n; neighbour++) {
            if (adj[current][neighbour]) {
                if (distBob[neighbour] == -1) {
                    distBob[neighbour] = distBob[current]+1;
                    queueB[tailB++] = neighbour;
    }
}

}
}

//goal: find meeting point that is the worst of both dist
//skip a planet if unreachable by either
    int bestAnswer = Integer.MAX_VALUE;

    for (int v = 0; v < n; v++) {
            if (distAlice[v] == -1 || distBob[v] == -1) 
                continue;
            int slower = Math.max(distAlice[v], distBob[v]);
            if (slower < bestAnswer) {
                bestAnswer = slower;


    }

    }

            io.println(bestAnswer);
            io.close();

            }

            }