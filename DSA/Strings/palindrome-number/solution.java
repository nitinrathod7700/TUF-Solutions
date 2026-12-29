class Solution {
    public boolean isPalindrome(int n) {
        int rev = 0;
        int temp = n;
        while(temp > 0){
            int last = temp % 10;
            rev = rev * 10 + last;
            temp /= 10;
        }

        if(rev == n) return true;
        return false;
    }
}