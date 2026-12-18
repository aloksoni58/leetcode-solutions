class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        
        int total = numBottles;
        while(numBottles >= numExchange) {
            int empty = numBottles % numExchange;
            int filled = numBottles / numExchange;
            numBottles = filled + empty;
            total += filled;
        }
        return total;
    }
}