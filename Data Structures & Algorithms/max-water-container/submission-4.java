class Solution {
    public int maxArea(int[] heights) {
        /* 
        We are trying to find the two boundaries that can hold the most water
        Since we are traversing an array and looking for two values that are dependant on each other
        2 pointer likely yields the most effective solution 
        To calcuate the amount of water that a countainer can hold
        contWater = (r-l) * min(height[l],height[r])
        We want to move the left pointer if it's <= the height of the r pointer
        else we decrement the right pointer and make and calculate the maxWater
        */
        int l = 0 , r = heights.length - 1 , maxWater = 0;

        while(l < r){
            int contWater = (r-l) * Math.min(heights[l], heights[r]);
            maxWater = Math.max(maxWater, contWater);
            if(heights[l] <= heights[r]){
                l++;
            }else{
                r--;
            }
        }

        return maxWater;
    }
}
