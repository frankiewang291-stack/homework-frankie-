/**
 * Classwork 20261217 - Question 1 (20 marks)
 *
 * DP1 (Java). Complete the four methods below.
 * Do NOT change the data, the method signatures or show().
 *
 * Save this file as Q1_YourName.java, change the class name below to match,
 * then compile it and run it (javac Q1_YourName.java; java Q1_YourName).
 * The comments in main() give the output you should see when each method is correct.
 */
public class Q1 {

    // ------------------------------------------------------------------
    // Provided data - do not change these lines
    // ------------------------------------------------------------------
    static String[] titles = {"Dune", "Emma", "Hamlet", "Iliad", "Jaws", "Kim", "Ulysses", "", ""};
    static int[]    copies = { 3,      2,      0,       4,      1,     2,    5,        0,  0 };
    static int count = 7;          // number of books currently in the catalogue

    // ------------------------------------------------------------------
    // (a) 4 marks - linear search, only the books currently in the catalogue
    // ------------------------------------------------------------------
          public static int findTitle(String title) {
        for(int i = 0;i<count;i++) {
        	if(titles[i].equals(title))
        		return i;
        }
        return -1;
    }

    // ------------------------------------------------------------------
    // (b) 6 marks - insert at position, shift the later books right
    // ------------------------------------------------------------------
         public static void insertTitle(int position, String title) {
        if(count == titles.length)
        	return;
        if (position<0 || position > count)
        	return;
        for (int i = count;i>position;i--) {
        	titles[i]=titles[i-1];
        	copies [i]=copies[i-1];
        }
        titles[position]=title;
        copies[position]=0;
        count = count +1; 
    
    }

    // ------------------------------------------------------------------
    // (c) 6 marks - remove at position, shift the later books left
    // ------------------------------------------------------------------
    
         public static void removeTitle(int position) {
        if (count==titles.lenth)
        	return;
        if (position<0 || position > count)
        	return;
        for(int i = position;i<count-1;i++);
        titles[i]=titles[i+1];
        copies [i]=copies[i+1];
    }
    copies[count]=0;
    titles[count]=0;
    count = count -1;
    
    
    }

    // ------------------------------------------------------------------
    // (d) 4 marks - find a book by title and remove it
    // -----------------------------------------------------------------
         public static void removeByTitle(String title) {
        int position =findTitle(title);
        is( position!=1)
        removeTitle(position);

    }

    // ------------------------------------------------------------------
    // Provided: prints the catalogue. Do not change this method.
    // ------------------------------------------------------------------
    public static void show() {
        System.out.print("count = " + count + "\n  titles: ");
        for (int i = 0; i < titles.length; i++) {
            if (i > 0) System.out.print(" | ");
            System.out.print(titles[i].equals("") ? "_" : titles[i]);
        }
        System.out.print("\n  copies: ");
        for (int i = 0; i < copies.length; i++) {
            if (i > 0) System.out.print(" | ");
            System.out.print(copies[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        show();

        System.out.println("(a) findTitle(\"Jaws\") = " + findTitle("Jaws") + "   expected 4");
        System.out.println("(a) findTitle(\"Zzz\")  = " + findTitle("Zzz") + "   expected -1");

        insertTitle(2, "Moby");
        System.out.print("(b) after insertTitle(2, \"Moby\"):\n");
        show();   // expected: Dune | Emma | Moby | Hamlet | Iliad | Jaws | Kim | Ulysses | _
                  //           copies: 3 | 2 | 0 | 0 | 4 | 1 | 2 | 5 | 0     count = 8

        removeTitle(0);
        System.out.print("(c) after removeTitle(0):\n");
        show();   // expected: Emma | Moby | Hamlet | Iliad | Jaws | Kim | Ulysses | _ | _
                  //           copies: 2 | 0 | 0 | 4 | 1 | 2 | 5 | 0 | 0          count = 7

        removeByTitle("Kim");
        System.out.print("(d) after removeByTitle(\"Kim\"):\n");
        show();   // expected: Emma | Moby | Hamlet | Iliad | Jaws | Ulysses | _ | _ | _
                  //           copies: 2 | 0 | 0 | 4 | 1 | 5 | 0 | 0 | 0          count = 6
    }
}
