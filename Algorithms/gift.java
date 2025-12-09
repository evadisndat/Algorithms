package Algorithms;


public class gift {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt();              //number of gifts
        String bestName = ""; // to store name of bestfun gift
        int bestFun = Integer.MIN_VALUE;  // to store highest fun value

        for (int i = 0; i < n; i++) { // Loop through each gift
            String name = io.getWord();   //get gift name
            int fun = io.getInt();        //get fun value of gift

            if (fun > bestFun) { // if this gift has more fun than the current best
                bestFun = fun; // update best fun value
                bestName = name; // update best gift name
            }
        }

        io.println(bestName);             
        io.close();                      
    }
}
