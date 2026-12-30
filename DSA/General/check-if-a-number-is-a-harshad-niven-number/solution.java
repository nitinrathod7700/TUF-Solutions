class Solution {
    public boolean isHarshad(int n) {
        // Your code goes here
        int temp = n;
        int sum = 0;

        while(temp > 0){
            int last = temp % 10;
            sum = sum + last;
            temp /= 10;
        }
        if(n % sum == 0){
            return true;
        }
        return false;

    }
}