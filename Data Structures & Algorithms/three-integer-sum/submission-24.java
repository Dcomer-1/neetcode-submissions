class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Set<List<Integer>> seen = new HashSet<>();
        
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int l = i+1, r = nums.length -1;
            while(l < r){
                if(nums[i] + nums[l] + nums[r] == 0){
                    seen.add(List.of(nums[i],nums[l],nums[r]));
                    l++; 
                    r--;
                }else if((nums[i] + nums[l] + nums[r]) > 0){
                    r--;
                }else{
                    l++;
                }
            } 
        }

        for(List<Integer> item : seen){
            res.add(item);
        }

        return res;
    }
}
