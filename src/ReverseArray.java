/**
 * ReverseArray.java
 *
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        23.11.2026
 */
public class ReverseArray {

    public static void reverseArray(int[] arr, int left, int right) {

        //Step 1: stopping when pointers meet or cross (base case)
        if (left >= right) {
            return;
        }

        //Step 2: storing the value at left in a temporary variable
        int temp = arr[left];

        //Step 3: moving the value at right to left
        arr[left] = arr[right];

        //Step 4: putting the temporary value at right
        arr[right] = temp;

        //Step 5: recursing inward toward the center
        reverseArray(arr, left + 1, right - 1);
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}
/* Expected Output:

Original array:
        10 20 30 40 50

Reversed array:
        50 40 30 20 10
*/


//Measurement       Complexity        Explanation
//Time complexity      O(n)     every recursive call moves left and right by 1
//                              so total work comes out as O(n)