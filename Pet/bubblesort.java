// Your Name your.email@example.com
// For CTE Software Development 1
// Instructor Mr Gross

public class bubblesort {

    // This function swaps two adjacent elements in the array
    public static int[] swapTwoArrayElements(int[] arrayToSwap, int lowerIndex) {
        int temp;

        temp = arrayToSwap[lowerIndex];
        arrayToSwap[lowerIndex] = arrayToSwap[lowerIndex + 1];
        arrayToSwap[lowerIndex + 1] = temp;

        return arrayToSwap;
    }

    // This function prints the contents of an array
    public static void printArray(int[] array) {
        for (int number : array) {
            System.out.print(number + " ");
        }
        System.out.println(); // Newline after printing array
    }

    public static void main(String[] args) {
        // This creates the array
        int[] arrayToSort = {1, 3, 4, 5, 1, 23, 57, 126, 4, 543, 345, 23, 12, 45, 67, 97};

        // Print the unsorted array
        System.out.println("Unsorted array:");
        printArray(arrayToSort);

        // Set a flag variable to control the while loop
        boolean doswap = true;

        // Bubble sort using while loop and doswap flag
        while (doswap) {
            doswap = false; // Assume no swaps needed

            for (int i = 0; i < arrayToSort.length - 1; i++) {
                if (arrayToSort[i] > arrayToSort[i + 1]) {
                    // If elements are out of order, swap them
                    arrayToSort = swapTwoArrayElements(arrayToSort, i);
                    doswap = true; // Mark that we did a swap
                }
            }
        }

        // Print the sorted array
        System.out.println("Sorted array:");
        printArray(arrayToSort);
    }
}
