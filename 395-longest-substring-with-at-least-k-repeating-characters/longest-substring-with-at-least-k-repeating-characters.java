class Solution {
    public int longestSubstring(String s, int k) {
        int maxLength = 0;

        for (int target = 1; target <= 26; target++) {
            int[] freq = new int[26];

            int left = 0;
            int right = 0;
            int unique = 0;
            int countAtLeastK = 0;

            while (right < s.length()) {

                if (unique <= target) {
                    int index = s.charAt(right) - 'a';

                    if (freq[index] == 0) {
                        unique++;
                    }

                    freq[index]++;

                    if (freq[index] == k) {
                        countAtLeastK++;
                    }

                    right++;
                } else {
                    int index = s.charAt(left) - 'a';

                    if (freq[index] == k) {
                        countAtLeastK--;
                    }

                    freq[index]--;

                    if (freq[index] == 0) {
                        unique--;
                    }

                    left++;
                }

                if (unique == target && unique == countAtLeastK) {
                    maxLength = Math.max(maxLength, right - left);
                }
            }
        }

        return maxLength;
    }
}