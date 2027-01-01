class Solution {
    public int characterReplacement(String s, int k) {
        /* 
        track res 
        create a HashSet to 
        
        */

        int maxLength = 0;
        Set<Character> chars = new HashSet<>();

        for(char c : s.toCharArray()){
            chars.add(c);
        }

        for(char c : chars){
            int count = 0, l = 0;
            for(int r = 0; r < s.length(); r++){
                if(s.charAt(r) == c){
                    count++;
                }

                while((r - l + 1) - count > k){
                    if(s.charAt(l) == c){
                        count--;
                    }
                    l++;
                }

                maxLength = Math.max(maxLength,(r-l+1));
            }
        }

        return maxLength;
    }
}
