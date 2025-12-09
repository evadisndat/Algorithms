package Algorithms;
public class Ofugsnuid {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt(); // number of integers
        int[] nums = new int[n]; // array to store the integers

        for (int i = 0; i < n; i++) { // read each integer
            nums[i] = io.getInt(); // store the integer in the array
        }

        for (int i = n - 1; i >= 0; i--) { // print the integers in reverse order
            io.println(nums[i]); // print the integer at index i
        }

        io.close();
    }
}
