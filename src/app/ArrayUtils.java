package app;

class ArrayUtils {

    @MethodInfo(
            name = "mergeSort",
            returnType = "void",
            description = "Stable merge sort in ascending order using auxiliary buffer"
    )
    @Author(firstName = "John", lastName = "Dowe")
    public static void mergeSort(int[] array) {
        if (array == null || array.length < 2) return;
        int[] temp = new int[array.length];
        mergeSort(array, temp, 0, array.length - 1);
    }

    private static void mergeSort(int[] a, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(a, temp, left, mid);
        mergeSort(a, temp, mid + 1, right);
        merge(a, temp, left, mid, right);
    }

    private static void merge(int[] a, int[] temp, int left, int mid, int right) {
        // Copy to temp
        for (int i = left; i <= right; i++) temp[i] = a[i];

        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) a[k++] = temp[i++];
            else                    a[k++] = temp[j++];
        }
        while (i <= mid) a[k++] = temp[i++];
        // right half leftovers are already in place
    }

    @MethodInfo(
            name = "binarySearch",
            returnType = "int",
            description = "Iterative binary search; returns index or -1 if not found"
    )
    @Author(firstName = "Alice", lastName = "Smith")
    public static int binarySearch(int[] array, int target) {
        if (array == null || array.length == 0) return -1;
        int lo = 0, hi = array.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (array[mid] == target) return mid;
            if (array[mid] < target)  lo = mid + 1;
            else                      hi = mid - 1;
        }
        return -1;
    }
}
