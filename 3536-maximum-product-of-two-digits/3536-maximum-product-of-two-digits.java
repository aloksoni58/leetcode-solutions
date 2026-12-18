class Solution {
    public int maxProduct(int n) {
        
        int m1 = n % 10;
        int m2 = 0;
        n /= 10;

        while(n != 0) {
            if(n % 10 >= m1) {
                m2 = m1;
                m1 = n % 10;
            } else if(n % 10 > m2 && n % 10 != m1) {
                m2 = n % 10;
            }
            n /= 10;
        }
        return m1 * m2;
    }
}