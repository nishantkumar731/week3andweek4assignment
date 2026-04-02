
import java.util.*;

class Asset {
    String name;
    double returnRate, volatility;

    Asset(String n, double r, double v) {
        name = n; returnRate = r; volatility = v;
    }

    public String toString() {
        return name + ":" + returnRate + "%";
    }
}

public class problem4 {

    // Merge Sort (Ascending returnRate - Stable)
    static void mergeSort(Asset[] arr, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;

        mergeSort(arr, l, m);
        mergeSort(arr, m + 1, r);

        Asset[] temp = new Asset[r - l + 1];
        int i = l, j = m + 1, k = 0;

        while (i <= m && j <= r)
            temp[k++] = (arr[i].returnRate <= arr[j].returnRate) ? arr[i++] : arr[j++];

        while (i <= m) temp[k++] = arr[i++];
        while (j <= r) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, l, temp.length);
    }

    // Quick Sort (DESC return + ASC volatility)
    static void quickSort(Asset[] arr, int l, int h) {
        if (l < h) {
            int p = partition(arr, l, h);
            quickSort(arr, l, p - 1);
            quickSort(arr, p + 1, h);
        }
    }

    static int partition(Asset[] arr, int l, int h) {
        Asset pivot = arr[h];
        int i = l - 1;

        for (int j = l; j < h; j++) {
            if (arr[j].returnRate > pivot.returnRate ||
                    (arr[j].returnRate == pivot.returnRate &&
                            arr[j].volatility < pivot.volatility)) {

                i++;
                Asset t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }
        }

        Asset t = arr[i + 1]; arr[i + 1] = arr[h]; arr[h] = t;
        return i + 1;
    }

    public static void main(String[] args) {
        Asset[] a = {
                new Asset("AAPL",12,5),
                new Asset("TSLA",8,7),
                new Asset("GOOG",15,4)
        };

        mergeSort(a,0,a.length-1);
        System.out.println("Merge: " + Arrays.toString(a));

        quickSort(a,0,a.length-1);
        System.out.println("Quick Desc: " + Arrays.toString(a));
    }
}