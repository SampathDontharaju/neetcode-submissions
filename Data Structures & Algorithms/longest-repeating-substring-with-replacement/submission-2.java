class Solution {
    public int characterReplacement(String s, int k) {

        int l = 0;
        int r = 0;

        int maxLen = 0;
        int maxFreq = 0;

        Map<Character, Integer> charCount = new HashMap<>();

        while (r < s.length()) {

            char current = s.charAt(r);

            charCount.put(current,
                charCount.getOrDefault(current, 0) + 1);

            maxFreq = Math.max(maxFreq, charCount.get(current));

            if ((r - l + 1 - maxFreq) > k) {

                char leftChar = s.charAt(l);

                charCount.put(leftChar, charCount.get(leftChar) - 1);

                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);

            r++;
        }

        return maxLen;
    }
}