package bench;

public class MergeSort {
    public static void sort(int[] a) {
        if (a == null || a.length < 2) return;
        int[] aux = new int[a.length];
        ms(a, aux, 0, a.length - 1);
    }
    private static void ms(int[] a, int[] aux, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        ms(a, aux, lo, mid);
        ms(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
    }
    private static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (aux[i] <= aux[j]) a[k++] = aux[i++];
            else a[k++] = aux[j++];
        }
        while (i <= mid) a[k++] = aux[i++];
        while (j <= hi) a[k++] = aux[j++];
    }
}
