/**
 * Classwork 20261217 - Question 2 (20 marks)
 *
 * DP1 (Java). Complete the two methods below.
 * Do NOT change the data, the method signatures or show().
 *
 * Save this file as Q2_YourName.java, change the class name below to match,
 * then compile it and run it (javac Q2_YourName.java; java Q2_YourName).
 * The comments in main() give the output you should see when each method is correct.
 */
public class Q2 {

    // ------------------------------------------------------------------
    // Provided data - do not change this line
    // ------------------------------------------------------------------
    static int[] points = {48, 35, 62, 27, 51, 44, 39, 57};

    // ------------------------------------------------------------------
    // (b) 6 marks - ascending bubble sort with early stop;
    //               return the number of passes actually made
    // ------------------------------------------------------------------
    public static int bubbleSort(int[] a) {
        // TODO
        return 0;
    }

    // ------------------------------------------------------------------
    // (c) 6 marks - linear search; return the index, or -1 if not found
    // ------------------------------------------------------------------
    public static int linearSearch(int[] a, int key) {
        // TODO
        return -1;
    }

    // ------------------------------------------------------------------
    // Provided: prints an array. Do not change this method.
    // ------------------------------------------------------------------
    public static void show(int[] a) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(a[i]);
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        System.out.print("start:  ");
        show(points);

        // (a) Do the trace for passes 1 and 2 in the comment block at the end.

        int[] copy = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            copy[i] = points[i];
        }

        int passes = bubbleSort(copy);
        System.out.print("sorted: ");
        show(copy);                                    // expected [27, 35, 39, 44, 48, 51, 57, 62]
        System.out.println("passes = " + passes + "   expected 5");

        System.out.println("linearSearch(sorted, 27) = " + linearSearch(copy, 27) + "   expected 0");
        System.out.println("linearSearch(sorted, 99) = " + linearSearch(copy, 99) + "   expected -1");
    }
}

/*
 * ==================================================================
 * Written answers (Q2(a), Q2(c) and Q2(d)) - complete the comments below.
 * ==================================================================
 *
 * (a) 4 marks - the array after pass 1 and after pass 2.
 *     Pass 1: ______________________________________________________
 *     Pass 2: ______________________________________________________
 *
 * (c) 6 marks - number of comparisons.
 *     Key is the first element: ______   Key is not present: ______
 *
 * (d) 4 marks - DP1 only
 *     Big-O of bubble sort:   O(________)
 *     Big-O of linear search: O(________)
 *
 *     Why does bubble sort have that complexity?
 *     ______________________________________________________________
 *     ______________________________________________________________
 */
