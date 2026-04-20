public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int key = 30;
        int pos = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                pos = i;
                break;
            }
        }

        System.out.println(pos);
    }
}