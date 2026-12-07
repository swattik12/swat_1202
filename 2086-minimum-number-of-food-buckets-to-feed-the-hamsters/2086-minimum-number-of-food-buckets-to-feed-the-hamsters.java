class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // 1. Already fed by a bucket on its left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // 2. Greedily place a bucket on its right (can also feed i + 2)
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // 3. Otherwise, place a bucket on its left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // 4. Trapped hamster with no adjacent empty space
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}