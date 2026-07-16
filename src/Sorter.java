
public class Sorter {
	private Metrics metrics;

    public Sorter(Metrics metrics) {
        this.metrics = metrics;
    }

    public void insertionSort(int[] arr) {
        metrics.reset();
        long startTime = System.nanoTime();
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                metrics.comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    metrics.swaps++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
        metrics.executionTimeNs = System.nanoTime() - startTime;
    }

    public void quickSort(int[] arr) {
        metrics.reset();
        long startTime = System.nanoTime();
        quickSortHelper(arr, 0, arr.length - 1);
        metrics.executionTimeNs = System.nanoTime() - startTime;
    }

    private void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            metrics.comparisons++;
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        metrics.swaps++;
    }

    public void countingSort(int[] arr) {
        metrics.reset();
        long startTime = System.nanoTime();

        if (arr.length == 0) return;

        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            metrics.comparisons++;
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - min]++;
            metrics.swaps++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
            metrics.swaps++;
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = output[i];
            metrics.swaps++;
        }

        metrics.executionTimeNs = System.nanoTime() - startTime;
    }
}
