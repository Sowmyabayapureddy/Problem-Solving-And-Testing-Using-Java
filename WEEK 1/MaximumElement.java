public class MaximumElement {
    public static void main(String[] args) {
       int[] arr = {10, 45, 23, 89, 12};

       int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];  // update max
            }
        }

        System.out.println("Maximum element is: " + max);
    }
}
