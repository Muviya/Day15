class NextGreatest{
    public static void main(String[] args) {
        int[] arr = {5,2,7,1,3,8,4};
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = -1; 
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    result[i] = arr[j];
                    break; 
                }
            }
        }
        System.out.print("Next greatest elements: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
