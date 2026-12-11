class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // n number of piles 
        // h hours to eat all the banannas
        // we want to search for the pile that will be our hourly rate
        // we want that num to be the smallest possible
        // two pass to get the total num of banannas 
        // divide total /  piles[i] if > h continue else Math.min to track
        // the smallest int that satifies the conditions

        int minRate = 0, l = 1, r = Arrays.stream(piles).max().getAsInt() ;
        

        while(l <= r){
            //calculate the middle possible speed within our range 
            int mid = (l+r) / 2;
            System.out.println(mid);
            long totalTime = 0;
            //iterate through the entire list to get the total time it would take
            //with our current speed
            for(int p: piles){
                totalTime += Math.ceil((double)p/mid);
            }
            //if that tiem is less than or equal to our total allotted time
            //we set that as the rate
            //we then go on to check if there is a smaller number that exists that satisfies the condtions
            // by halfing it again
            if(totalTime <= h ){
                minRate = mid;
                r = mid - 1;
            //otherwise we see if there's a larger number that will statisfy the condition
            }else{
                l = mid + 1;
            }
        }

        return minRate;
    }
}
