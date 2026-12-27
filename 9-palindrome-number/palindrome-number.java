class Solution {
    public boolean isPalindrome(int n) {
        int copy = n;
        int revNum = 0;
        while(n > 0){
            int lastDig = n % 10;
            revNum = (revNum * 10) + lastDig;
            n /= 10;
        }
        return revNum == copy;
    }
}