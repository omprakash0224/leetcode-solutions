class Solution {
    public int reverse(int x) {
        int revNum = 0;
        while(x != 0){
            int Ld = x % 10;
            // Check for overflow before updating revNum
            if (revNum > Integer.MAX_VALUE/10 || (revNum == Integer.MAX_VALUE/10 && Ld > 7)) {
                return 0; // Overflow condition
            }
            if (revNum < Integer.MIN_VALUE/10 || (revNum == Integer.MIN_VALUE/10 && Ld < -8)) {
                return 0; // Underflow condition
            }
            revNum = (revNum * 10) + Ld;
            x = x / 10;
        }
        return revNum;
    }
}