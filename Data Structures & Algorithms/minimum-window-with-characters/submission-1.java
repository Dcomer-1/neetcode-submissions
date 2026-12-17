class Solution {
    public String minWindow(String s, String t) {
        /* 
        Track how many necessary chars we have and need
            need will equal the length of String t
            have changes and will be intialized at 0
            l = 0
            res = {0,0}
            minLength = Integer.MAX_VALUE
        Create two hashMaps to track chars and nums
            CountT
            CurrentWind
        build the countT map
            For char c : t.toCharArray()
                countT[c] = countT[c].getOrDefault(c,0) + 1;
        Then iterate through s and build currentWind
            use for loop with r for length of s
            We expand the window right and add to currentWind    
            we check if 
            countT.containsKey(s[c]) and currentWind[s[r]] = CountT[s[r]]
                Then we increment have
        until we have enough of each char then we shrink 
        If have = need
            if((r-l+1) < minLength){
                res[0] = l
                res[1] = r
                minLength = (r-l+1)
            }
            If countT.containsKey(s[c]) && currentWind[s[c]] < countT[s[c]]:
                have--;
            
            l++;
        */
        if(t.isEmpty()){
            return "";
        }

        Map<Character,Integer>countT = new HashMap<>();
        Map<Character,Integer>currWindow = new HashMap<>();
        int have = 0, l = 0, minLength = Integer.MAX_VALUE;
        int[] res = {0,0};
        String ans = "";

        for(char c : t.toCharArray()){
            countT.put(c,countT.getOrDefault(c,0) + 1);
        }

        int need = countT.size();
        
        for(int r = 0; r < s.length(); r++){
            char c = s.charAt(r);
            currWindow.put(c,currWindow.getOrDefault(c,0) + 1);

            if(countT.containsKey(c) && currWindow.get(c).equals(countT.get(c))){
                have++;
            }

            while(have == need){
                char left = s.charAt(l);

                if((r-l+1) < minLength){
                    res[0] = l;
                    res[1] = r;
                    minLength = (r-l+1);
                }               
                currWindow.put(left,currWindow.get(left) - 1);

                if(countT.containsKey(left) && currWindow.get(left) < countT.get(left)){
                    have--;
                } 
                l++;              
            }

        }
        
        return minLength == Integer.MAX_VALUE ? "" : s.substring(res[0],res[1]+1);

    }
}
