class Solution {
    public int[] applyOperations(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                arr[i] = 2 * arr[i];
                arr[i + 1] = 0;
            }
        }

        int k = 0;
        for (int j = 0; j < n; j++) {

            // arr[j] == 0;contniue and keep j here

            if (arr[j] != 0) {
                int temp = arr[j];
                arr[j] = arr[k];
                arr[k] = temp;

                k++;
            }
        }

        return arr;
        //retun
    }
}