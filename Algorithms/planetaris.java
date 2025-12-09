
package Algorithms;
public class planetaris {
    public static void main(String[] args) {
        
    
    Kattio io = new Kattio(System.in,System.out);

    int n = io.getInt();  //number of systems - inputs
    int a = io.getInt(); //total ships he has (budget)

    int[] need = new int[n]; //Array: ships Atli sends to beat each system
    for(int i= 0; i < n; i++) {
        int e = io.getInt();  // ships finni sends (e)
        need[i] = e+1; // atli has to send more than finni
    }
// shell sort
    for (int gap = n/2; gap > 0; gap /= 2) { //start with large gaps
    for (int i = gap; i < n; i++) {
        int temp = need[i];
        int j = i;
        while (j >= gap && need[j - gap] > temp) {
            need[j] = need[j - gap];
            j -= gap;
        }
        need[j] = temp;
    }
}

    //count the wins
        int sum =0;
        int wins = 0;
        for(int i = 0; i<n; i++) {
            if (sum + need[i] <=a) {
                sum += need[i];
                wins++;

            } else{
                break;
            }
        }
        io.println(wins);
        io.close();
    }
}


