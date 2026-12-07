class Solution {
    public int minimumBuckets(String s) {

        int n = s.length();
        int cnt = 0;
        char[] arr = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] != 'H') {
                continue;
            }

            // right fed ?
            if (i < n - 1 && arr[i + 1] == 'B') {
                continue;
            }

            //left fed ?
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            //go right
            if (i < n - 1 && arr[i + 1] == '.') {
                cnt++;
                arr[i + 1] = 'B';

                // go left
            } else if (i > 0 && arr[i - 1] == '.') {
                cnt++;
                arr[i - 1] = 'B';

                // no case
            } else {
                return -1;
            }
        }

        return cnt;
        // retunr ans
    }
}