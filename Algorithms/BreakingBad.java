package Algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class BreakingBad {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);
    
        int N = io.getInt(); // number of items
        String[] items = new String[N];
        Map<String, Integer > nameTold = new HashMap<>();

        //read item names and map them to IDs
        for (int i = 0; i < N; i++) {
            items[i] = io.getWord();
            nameTold.put(items[i], i);
    }

        int M = io.getInt(); // number of suscpicious parts
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < N; i++) graph.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            String a = io.getWord();
            String b = io.getWord();
            int u = nameTold.get(a);
            int v = nameTold.get(b);
            graph.get(u).add(v);
            graph.get(v).add(u);

        }

        int[] color = new int[N]; // 0= uncolored, 1=Walter -1= jesse 
        boolean possible = true;

        for (int i = 0; i < N && possible; i++) {
            if (color[i] == 0) {
                possible = bfsColor(graph, color, i);
            }
        }

        if (!possible) {
            io.println("impossible");
        }else{
            List<String> walter = new ArrayList<>();
            List<String> jesse = new ArrayList<>();

            for (int i = 0; i < N; i++) {
                if (color[i] ==1) walter.add(items[i]);
                else jesse.add(items[i]);
            }

            for (String s : walter) io.print(s + " ");
            io.println();
            for (String s : jesse) io.print(s + " ");
            io.println();
            }

            io.close();
        }

            static boolean bfsColor(List<List<Integer>>graph, int[] color, int start) {
                Queue<Integer> q = new LinkedList<>();
                color[start] = 1;
                q.add(start);

                while (!q.isEmpty()) {
                    int node = q.poll();
                    for (int neighbor : graph.get(node)){
                        if (color[neighbor] == 0) {
                            color[neighbor] = -color[node];
                            q.add(neighbor);
                        } else if  (color[neighbor] == color[node]) {
                            return false;
                        }
                        }
                    }
                return true;
                }
            }

        
    

