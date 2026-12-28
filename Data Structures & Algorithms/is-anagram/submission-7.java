class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> seen1 = new HashMap<>();
        Map<Character, Integer> seen2 = new HashMap<>();

        for(Character c : s.toCharArray()){
            if(seen1.containsKey(c)){
                seen1.put(c, seen1.get(c) + 1); 
            }else{
                seen1.put(c,1);
            }
        }

        for(Character c : t.toCharArray()){
            if(seen2.containsKey(c)){
                seen2.put(c, seen2.get(c) + 1); 
            }else{
                seen2.put(c, seen2.getOrDefault(c,0) + 1);
            }
        }

        return seen1.equals(seen2);
    }
}
