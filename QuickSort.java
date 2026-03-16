package bench;

public class QuickSort {
    public static void sort(int[] a) {
        if (a == null || a.length < 2) return;
        qs(a, 0, a.length - 1);
    }
    private static void qs(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        qs(a, lo, p - 1);
        qs(a, p + 1, hi);
    }
   
    private static int partition(int[] a, int lo, int hi) {
        int pivot = a[lo], i = lo + 1, j = hi;
        while (true) {
            while (i <= hi && a[i] <= pivot) i++;
            while (a[j] > pivot) j--;
            if (i < j) {
                int t = a[i]; a[i] = a[j]; a[j] = t;
                i++; j--;
            } else break;
        }
        a[lo] = a[j]; a[j] = pivot;
        return j;
    }
}

