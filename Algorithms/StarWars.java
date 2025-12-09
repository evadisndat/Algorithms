package Algorithms;

//given a number n(multiple of 3)
//a list of n integers
//reorder - first third goes to middle
//middle third goes to front
//last third stays at the end. split into thirds
public class StarWars {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt();
        int[] a = new int[n];   //read how many numbers

        for (int i=0; i < n; i++) {
            a[i] = io.getInt();     //read all the numbers
        }

        //selection sort
        for (int i=0; i<n-1; i++){
            int min = i; 
            for (int j = i+1; j < n; j++){
                if(a[j] < a[min]) {
                    min = j;
                }
            }

            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }

   
        int third = n/3;

        for (int i =third; i<2 *third; i++) {
            io.print(a[i] + "  ");
        }//print the middle third

        for (int i = 0; i< third; i++){
            io.print(a[i]+ " ");
        } //print the last third

        for (int i = 2 *third; i < n; i++){
            io.print(a[i]+ " ");
        }

        io.println();
        io.close();


        




    }
    
}
