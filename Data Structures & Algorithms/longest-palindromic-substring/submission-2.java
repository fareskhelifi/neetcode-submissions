class Solution {
    public String longestPalindrome(String s) {
        int resultLength = 0;
        int startIdx = 0, endIdx = 0;

        for (int i = 0; i < s.length(); i++) {
            int[] odd = expandPalindrome(i, i, s);
            int length = odd[2];
            if (length > resultLength) {
                resultLength = length;
                startIdx = odd[0];
                endIdx = odd[1];
            }
            int[] even = expandPalindrome(i, i + 1, s);
            int lengthTwo = even[2];
            if (lengthTwo > resultLength) {
                resultLength = lengthTwo;
                startIdx = even[0];
                endIdx = even[1];
            }
        } 

        return s.substring(startIdx, endIdx + 1);
    }

    private int[] expandPalindrome(int start, int end, String s) {
        int startIdx = 0, endIdx = 0;

        while (start >= 0 && end < s.length() 
                && s.charAt(start) == s.charAt(end)) {
                    startIdx = start--;
                    endIdx = end++;
                }

        return new int[] {startIdx, endIdx, endIdx - startIdx + 1};
    }
}
