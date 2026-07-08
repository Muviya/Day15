import java.util.Arrays;
public class SortOddEven {
    public static void main(String[] args) {
        int[] input = {5, 2, 7, 1, 3, 8, 4};
        int[] odd = new int[input.length];
        int[] even = new int[input.length];
        int oddCount = 0, evenCount = 0;
        for (int num : input) {
            if (num % 2 == 0) {
                even[evenCount++] = num; 
            } else {
                odd[oddCount++] = num; 
            }
        }
        odd = Arrays.copyOf(odd, oddCount);
        even = Arrays.copyOf(even, evenCount);
        Arrays.sort(odd);
        Arrays.sort(even);
        for (int i = 0; i < evenCount / 2; i++) {
            int temp = even[i];
            even[i] = even[evenCount - 1 - i];
            even[evenCount - 1 - i] = temp;
        }
        System.out.println("Odd numbers in ascending order: " + Arrays.toString(odd));
        System.out.println("Even numbers in descending order: " + Arrays.toString(even));
    }
}
