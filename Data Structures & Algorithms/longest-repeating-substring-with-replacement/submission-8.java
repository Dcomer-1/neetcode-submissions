class Solution {
    public int characterReplacement(String s, int k) {
        /* 
        Grow a window using a l and r pointer to trach the length of the largest substring with replacements
        use global variable  to track maxLength
        Use a variable to track replacements and everytime that we encounter a character that's not
        The most common, we decrement the variable and expand the window
        If said variable would become < 0 if we expand the window, then we reset said variable and window
        
        */
        int l = 0, maxLength = 0, maxCount=0;
        Map<Character,Integer>chars = new HashMap<>();
        for(int r = 0; r < s.length(); r++){
            chars.put(s.charAt(r), chars.getOrDefault(s.charAt(r),0)+1);
            maxCount = Math.max(maxCount, chars.get(s.charAt(r)));
            if((r-l+1) - maxCount > k){
                chars.put(s.charAt(l), chars.get(s.charAt(l)) - 1);
                l++;
            }
            maxLength = Math.max(maxLength, (r-l)+1);
        }

        return maxLength;
    }
}
