
import java.util.*;

public class problem5 {

    // Linear Search (first occurrence)
    static int linearSearch(String[] arr, String key) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(key)) {
                System.out.println("Linear Found at " + i + " comps=" + comparisons);
                return i;
            }
        }

        System.out.println("Not found comps=" + comparisons);
        return -1;
    }

    // Binary Search
    static int binarySearch(String[] arr, String key) {
        int l = 0, h = arr.length - 1, comps = 0;

        while (l <= h) {
            comps++;
            int m = (l + h) / 2;

            if (arr[m].equals(key)) {
                System.out.println("Binary Found at " + m + " comps=" + comps);
                return m;
            }
            else if (arr[m].compareTo(key) < 0) l = m + 1;
            else h = m - 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        String[] logs = {"accB","accA","accB","accC"};

        Arrays.sort(logs); // required for binary
        System.out.println("Sorted: " + Arrays.toString(logs));

        linearSearch(logs,"accB");
        binarySearch(logs,"accB");
    }
}