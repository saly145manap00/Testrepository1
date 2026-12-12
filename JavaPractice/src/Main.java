import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr1[] = new int[n];

        for (int i = 0; i < arr1.length; i++){
            arr1[i] = scanner.nextInt();
        }

        for (int i = 0; i < arr1.length - 1; i++){
            for (int j = 0; j < arr1.length - 1 - i; j++) {

                if (arr1[j] > arr1[j + 1]){
                    int temp = arr1[j];
                    arr1[j] = arr1[j + 1];
                    arr1[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }

    }
}