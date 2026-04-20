public class Main {
    public static void main(String[] args) {
        int[] arr = new int[6];
        arr[0] = 1; arr[1] = 2; arr[2] = 3; arr[3] = 4; arr[4] = 5;

        int pos = 2, val = 99, n = 5;

        for (int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = val;

        for (int i = 0; i <= n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}