package Algorithms;
//reads multiple test cases, for each;
//read n (num of last names) stop when n==0
//read n last names
//sort names by first 2 letter

//stable selection sort by 2 letter keys
//we find the minimum key in the suffix, then insert it at i by shifting not swapping
//how i preserbe order of equal key items
//assume every name has len >= 2

public class SortSorting {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in,System.out);

        while (true) { // until test case n==0
            int n = io.getInt(); // num names in this test
            if (n==0) break; 

            String[] names = new String[n]; //store names for this test
            for (int i = 0; i < n; i++) {
                names[i] = io.getWord(); //reads a last name - ASSume they are longer than 2 letters
            }

            //stable selection sorting
            //inner scan finds the smallest 2 letter key in i..n-1, inserts at i - shiftting whole block
            //to the right in order, no swapping
            for (int i=0; i < n-1; i++) { //pos im filling next (i)
                int min = i; //assume current pos is best (index of smallest 2 -letter key found so far in [i..n-1])
                for (int j=i+1; j < n; j++) { //start scanning the rest to find smaller key (unsorted [i+1...n-1])
                    String a = names[j].substring(0,2);  //key for candidate j
                    String b = names[min].substring(0,2); // key for current min
                    if (a.compareTo(b)<0) { //ONLY smaller, equals do not update
                        min = j; //earliest key who is equal wins --> update min
                        //when equal it does not update

                    }

                }
                //insert names[min] at position i by shifting blck right by 1
                //keeps relative order of all items stable
                String temp = names[min];  //the selected the minimum (chosen)
                for (int k = min; k>i; k--) { // shift entire block to the right by 1
                    names[k] = names[k-1]; //preserving the order inside the block
                }
                names[i] = temp; //insert min at pos i
            }

            for (int i = 0; i<n; i++) { //output sorted names fot this test case
                io.println(names[i]);
            }
            io.println(); //blankline
        }

        io.close();

    }
    
}
