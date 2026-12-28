class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> seen = new HashMap<>();
        List<List<String>> res = new ArrayList<>();
        // we want to sort the string before we store it in the map
        // That way the key will be the same for each group of anagrams
        for(String s : strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!seen.containsKey(key)){
                List<String> bucket = new ArrayList<>();
                bucket.add(s);
                seen.put(key, bucket);
            }else{
                seen.get(key).add(s);
            }
        }
        
        for(Map.Entry<String, List<String>> curr : seen.entrySet()){
            res.add(curr.getValue());
        }

        return res;
    }
}
