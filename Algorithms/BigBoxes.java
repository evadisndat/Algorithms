package Algorithms;


public class BigBoxes {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);
// Read number of items and boxes
        int numberOfItems = io.getInt();
        int numberOfBoxes = io.getInt();
// Read item weights
        int[] itemWeights = new int[numberOfItems];

// Find the heaviest item and total weight
        long biggestItem = 0;  
        long totalWeight = 0;  
        for (int i = 0; i < numberOfItems; i++) {
            itemWeights[i] = io.getInt();
            if (itemWeights[i] > biggestItem) {
                biggestItem = itemWeights[i];
            }
            totalWeight += itemWeights[i];
        }
// Binary search for the optimal maximum box weight


//search for smallest possible max weight that can fit in the boxes
        long left = biggestItem;   // The minimum possible max weight is the weight of the heaviest item
        long right = totalWeight;  // The maximum possible max weight is the total weight of all items
        long bestAnswer = totalWeight; // best answer initialized to total weight

        while (left <= right) { // While the search range is valid
            long middle = (left + right) / 2;  // Check the middle weight
// Determine how many boxes are needed with this max weight

            
            int usedBoxes = 1; // Start with one box
            long currentBoxWeight = 0; // Current weight in the box

            for (int i = 0; i < numberOfItems; i++) { // Iterate through each item
                if (currentBoxWeight + itemWeights[i] > middle) { // If adding this item exceeds the max weight

                    usedBoxes++; // Use a new box
                    currentBoxWeight = itemWeights[i];  // Start the new box with this item
                } else { // Otherwise, add the item to the current box
                    currentBoxWeight += itemWeights[i]; // Add item weight to current box
                }
            }

            if (usedBoxes <= numberOfBoxes) { // If we can fit all items in the available boxes
                bestAnswer = middle;   // Update best answer
                right = middle - 1;     // Try for a smaller maximum weight
            } else { // If we need more boxes than available
                left = middle + 1;     // Increase the minimum weight
            }
        }

        io.println(bestAnswer);
        io.flush();
    }
}
