class Solution {
    public int maxProfit(int[] prices) {
        /*
        We want to keep track of the max profit
        We keep a left and right pointer 
        where the left pointer is the buy price and the right pointer is the sell price
        We keep expanding the right pointer until profit is negative 
        Then we move the left pointer to the right position and set the right pointer l + 1
        While r < prices.length

        */
        int l = 0, r = l+1 , maxProf = 0;
        while(r < prices.length){
            int prof = prices[r] - prices[l];
            if(prof < 0 ){
                l = r;
                r = l + 1;
            }
            else{
                maxProf = Math.max(maxProf, prof);
                r++;
            }
        }
        return maxProf;
        
    }
}
