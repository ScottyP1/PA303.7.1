import java.util.*;

public class Main {

    static void main(String[] args) {
//        midElement();
//        stringArr();
//        intArr();
//        intArr2();
//        intArr4();
//        strArr();
//        sortArr();
//        randomArr();
        customArr();
    }

    /* Task 1: Write a program that creates an array of integers with a length of 3. Assign the values 1, 2, and 3 to the
     indexes. Print out each array element.
     */
    static void arrGenerator() {
        int[] arr = {1, 2, 3};
    }


    /* Task 2: Write a program that returns the middle element in an array. Give the following values to the integer
    array: {13, 5, 7, 68, 2} and produce the following output: 7
     */
    static void midElement() {
        int[] arr = {13, 5, 7, 68, 2};
        System.out.println(arr[(int) arr.length / 2]);
    }


    /*Task 3: Write a program that creates an array of String type and initializes it with the strings “red,” “green,”
    “blue,” and “yellow.” Print out the array length. Make a copy using the clone( ) method. Use the Arrays.toString( )
    method on the new array to verify that the original array was copied.
     */
    static void stringArr() {
        String[] arr = {"red", "green", "blue", "yellow"};
        System.out.println(arr.length);
        arr.clone().toString();
    }

    /* Task 4: Write a program that creates an integer array with 5 elements (i.e., numbers). The numbers can be any
    integers.  Print out the value at the first index and the last index using length - 1 as the index. Now try printing
     the value at index = length (e.g., myArray[myArray.length] ).  Notice the type of exception which is produced. Now
     try to assign a value to the array index 5. You should get the same type of exception.
     */
    static void intArr() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(arr[0]);
        System.out.println(arr[arr.length - 1]);
//        arr[5] = 6;
    }

    /* Task 5: Write a program where you create an integer array with a length of 5. Loop through the array and assign
    the value of the loop control variable (e.g., i) to the corresponding index in the array.
     */
    static void intArr2() {
        int[] arr = new int[5];
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = i;
        }
        for (int num : arr) {
            System.out.println(num);
        }
    }

    /* Task 6: Write a program where you create an integer array of 5 numbers. Loop through the array and assign the
    value of the loop control variable multiplied by 2 to the corresponding index in the array.
     */
    static void intArr3() {
        int[] arr = new int[5];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = i * 2;
        }
    }

    /* Task 7: Write a program where you create an array of 5 elements. Loop through the array and print the value of
    each element, except for the middle (index 2) element.
     */
    static void intArr4() {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i <= arr.length - 1; i++) {
            if (i == 2) continue;
            System.out.println(arr[i]);
        }
    }

    /* Task 8: Write a program that creates a String array of 5 elements and swaps the first element with the middle
    element without creating a new array.
     */
    static void strArr() {
        String[] arr = {"a", "b", "c", "d", "e"};

        int midIndex = (int) arr.length / 2;

        System.out.println("Before");
        for (String item : arr) {
            System.out.println(item);
        }

        String temp = arr[0];
        arr[0] = arr[midIndex];
        arr[midIndex] = temp;

        System.out.println("After");
        for (String item : arr) {
            System.out.println(item);
        }
    }

    /* Task 9: Write a program to sort the following int array in ascending order: {4, 2, 9, 13, 1, 0}. Print the array
     in ascending order, and print the smallest and the largest element of the array. The output will look like the
     following: Array in ascending order: 0, 1, 2, 4, 9, 13
    The smallest number is 0
    The biggest number is 13
     */
    static void sortArr() {
        int[] arr = {4, 2, 9, 13, 1, 0};
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));
        System.out.printf("Smallest: %d \nLargest: %d", arr[0], arr[arr.length - 1]);
    }

    /* Task 10: Create an array that includes an integer, 3 strings, and 1 double. Print the array.
     */
    static void randomArr() {
        Object[] arr = new Object[5];
        arr[0] = 1;
        arr[1] = "One";
        arr[2] = "Two";
        arr[3] = "Three";
        arr[4] = 0.01d;

        System.out.println(Arrays.toString(arr));
    }


    /* Task 11: Write some Java code that asks the user how many favorite things they have. Based on their answer,
    you should create a String array of the correct size. Then ask the user to enter the things and store them in the
    array you created. Finally, print out the contents of the array.
     */
    static void customArr() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number representing how many favorite things you own:");
        int userInput = sc.nextInt();
        String[] arr = new String[userInput];

        System.out.printf("You have %d favorite things. Now well enter them.\n", userInput);

        for (int i = 1; i <= userInput; i++) {
            System.out.printf("%d =>\n", i);
            arr[i - 1] = sc.next();
        }
        System.out.println(Arrays.toString(arr));

        sc.close();

    }


}
