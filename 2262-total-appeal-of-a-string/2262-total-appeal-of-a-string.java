class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        java.util.Arrays.fill(lastPos, -1);

        long totalAppeal = 0;
        long currentAppeal = 0; // Appeal sum of all substrings ending at i

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            currentAppeal += (i - lastPos[ch]);
            lastPos[ch] = i;
            totalAppeal += currentAppeal;
        }

        return totalAppeal;
    }
}