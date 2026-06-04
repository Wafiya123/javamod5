import java.util.Scanner;

public class Main {

    public static void printTargetSumSubsets(int[] arr, int idx,
                                             String set, int sos, int tar) {

        // Base case
        if (idx == arr.length) {
            if (sos == tar) {
                System.out.println(set + ".");
            }
            return;
        }

        // Include current element
        printTargetSumSubsets(arr, idx + 1,
                set + arr[idx] + ", ",
                sos + arr[idx], tar);

        // Exclude current element
        printTargetSumSubsets(arr, idx + 1,
                set,
                sos, tar);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int tar = sc.nextInt();

        printTargetSumSubsets(arr, 0, "", 0, tar);
    }
}