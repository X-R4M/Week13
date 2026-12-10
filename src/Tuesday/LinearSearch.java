package Tuesday;

public class LinearSearch {
    static void main() {
        int arr[] = {4, 2, 7, 5, 1};
        int targegt = 5;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == targegt) {
                System.out.println("The target is on position " + i);
            }

        }
        System.out.println("Target not found");
    }
}

