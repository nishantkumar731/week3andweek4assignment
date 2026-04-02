
import java.util.*;

public class problem6{

    // Linear Search
    static void linear(int[] arr, int key) {
        int comps = 0;
        for (int x : arr) {
            comps++;
            if (x == key) {
                System.out.println("Found comps=" + comps);
                return;
            }
        }
        System.out.println("Not found comps=" + comps);
    }

    // Binary Floor & Ceiling
    static void floorCeil(int[] arr, int key) {
        int l = 0, h = arr.length - 1;
        int floor = -1, ceil = -1;

        while (l <= h) {
            int m = (l + h) / 2;

            if (arr[m] == key) {
                floor = ceil = arr[m];
                break;
            }

            if (arr[m] < key) {
                floor = arr[m];
                l = m + 1;
            } else {
                ceil = arr[m];
                h = m - 1;
            }
        }

        System.out.println("Floor=" + floor + " Ceil=" + ceil);
    }

    public static void main(String[] args) {
        int[] risk = {10,25,50,100};

        linear(risk,30);
        floorCeil(risk,30);
    }
}
