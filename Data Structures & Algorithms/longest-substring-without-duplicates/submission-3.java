class Solution {
    public int lengthOfLongestSubstring(String s) {
        


        int l = 0;
        int r = 0;
        Map<Character,Integer> charCount = new HashMap<>();
        int maxLen = 0;
        while(l <= r && r < s.length()){
            if(!charCount.containsKey(s.charAt(r))){
                maxLen = Math.max(r-l+1, maxLen);
                charCount.put(s.charAt(r),1);
                r++;
            }else{
                charCount.remove(s.charAt(l));
                l++;
            }
        }
        return maxLen; 
    }
}
