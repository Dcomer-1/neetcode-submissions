class Solution {
    public int trap(int[] height) {
        

        /* 
        Using two pointer in order to track the max amount of water
        We need to track the total amount of water that can be collected at a position 
        given the highest boundary that we've tracked for both sides 
        We set pointers at 0 and height.length - 1 
        and incr/decrment them tracking the max boundary for both sides
        we move the left pointer if left height is less than or = the r height
        else we move the right 
        and calculate the max possible water = maxBoundary - height[i]
        a position potentially filled with water will have a height of 0
        */

        int l = 0, r = height.length - 1, maxLeft = height[l], maxRight = height[r];
        int total = 0;
        while(l <= r){
            if(height[l] <= height[r]){
                maxLeft = Math.max(maxLeft, height[l]);
                total += maxLeft - height[l];
                l++;
            }else{
                maxRight = Math.max(maxRight, height[r]);
                total += maxRight - height[r];
                r--;
            }
        }

        return total;
    }
}
