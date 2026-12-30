class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        // By default Java uses a variation of quicksort
        // this is nlogn time
        for(int i = 0; i < nums.length; i++){
            if(i > 0 && nums[i] == nums[i-1])continue;
            int l = i+1, r = nums.length - 1;
            
            while(l < r){
            int sum = nums[i] + nums[l] + nums[r];
                if(sum == 0){
                    res.add(new ArrayList<>(
                        Arrays.asList(nums[i], nums[l] ,nums[r])));
                    l++;
                    r--;
                    while(l < r && nums[l] == nums[l-1]){
                        l++;
                    }
                } else if (sum > 0){
                    r--;
                }else{
                    l++;
                }
            }
        }
        return res;
    }
}
