package Algorithms;


public class Divisible {
    static Kattio io = new Kattio(System.in, System.out);

    public static void main(String[] args) {
        int c = io.getInt();              
        while (c-- > 0) {
            int d = io.getInt();           
            int n = io.getInt();          

            long[] count = new long[d];   
            count[0] = 1;                  

            long prefix = 0;
            long ans = 0;

            for (int i = 0; i < n; i++) {
                long x = io.getLong();
                prefix = (prefix + x) % d;
                int mod = (int) prefix;
                ans += count[mod];         
                count[mod]++;              
            }

            io.println(ans);
        }
        io.flush();
    }
}
