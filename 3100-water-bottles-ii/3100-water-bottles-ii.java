class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        
        int total = numBottles;
        while(numBottles >= numExchange) {
            int empty = numBottles - numExchange;
            numExchange += 1;
            total += 1;
            numBottles = empty + 1;
        }
        return total;
    }
}