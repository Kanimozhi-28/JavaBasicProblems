public class oddeven {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int sumEven = 0, sumOdd = 0;

        System.out.print("Even: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
                sumEven += arr[i];
            }
        }

        System.out.print("\nOdd: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
                sumOdd += arr[i];
            }
        }

        System.out.println("\nSum of Even: " + sumEven);
        System.out.println("Sum of Odd: " + sumOdd);
    }
}
