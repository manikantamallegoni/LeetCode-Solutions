class Solution {
    public int minimumBuckets(String hamsters) {

        int count = 0;
        int n = hamsters.length();

        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Already served by a bucket on the left
                if (i > 0 && arr[i-1] == 'B') {
                    continue;
                }

                // Place bucket on right
                if (i < n-1 && arr[i+1] == '.') {
                    arr[i+1] = 'B';
                    count++;
                }

                // Otherwise place on left
                else if (i > 0 && arr[i-1] == '.') {
                    arr[i-1] = 'B';
                    count++;
                }

                else {
                    return -1;
                }
            }
        }

        return count;
    }
}