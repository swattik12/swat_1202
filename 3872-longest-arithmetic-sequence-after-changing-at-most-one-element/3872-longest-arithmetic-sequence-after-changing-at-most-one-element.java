class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        
        // L[i]: length of the longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }
        
        // R[i]: length of the longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }
        
        int maxLen = 2;
        // Case 0: No replacements (or just extending the start/end)
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, L[i]);
        }
        
        // Try replacing each index i
        for (int i = 0; i < n; i++) {
            // Case 1: Extend the arithmetic subarray ending at i - 1
            if (i > 0) {
                maxLen = Math.max(maxLen, L[i - 1] + 1);
            }
            // Case 2: Extend the arithmetic subarray starting at i + 1
            if (i < n - 1) {
                maxLen = Math.max(maxLen, R[i + 1] + 1);
            }
            // Case 3: Bridge the left and right sides through index i
            if (i > 0 && i < n - 1) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int leftLen = 1;
                    int rightLen = 1;
                    
                    if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                        leftLen = L[i - 1];
                    }
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        rightLen = R[i + 1];
                    }
                    
                    maxLen = Math.max(maxLen, leftLen + 1 + rightLen);
                }
            }
        }
        
        return maxLen;
    }
}