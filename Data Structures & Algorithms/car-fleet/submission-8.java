class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // A car cannot pass the car ahead
        // A car fleet is a set of cars driving at the same position and speed
        // if a car catches up to a fleet, it's considered part of the fleet

        //create stack
        //track fleets
        //compute the ammount of time it takes for a car to reach the end from its current position
        // iterate through an array and while there are still cars, 
        // if the current time is greater than what's on the stack pop
        // else add and iterate
        // at the end pop what's remaining on the stack as one fleet
        
        int[][]pair = new int[position.length][2];
        Stack<Double>cars = new Stack<>();
        int carFleets = 0;

        for(int j =0; j < position.length; j++){
            pair[j][0] = position[j];
            pair[j][1] = speed[j];
        }

        Arrays.sort(pair, (a,b) -> Integer.compare(b[0],a[0]));

        for(int[]p : pair){
            double time =  (double) (target - p[0]) / p[1];
            if(cars.isEmpty()){
                cars.add(time);
            }else{
                if(time > cars.peek()){
                    cars.pop();
                    carFleets += 1;
                    cars.add(time);
                }
            }
        }

        if(!cars.isEmpty()){
            while(!cars.isEmpty()){
                cars.pop();
            }
            carFleets += 1;
        }

        return carFleets;
    }
}
