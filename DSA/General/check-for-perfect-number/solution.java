class Solution {
    public boolean isPerfect(int n) {
        int i = 1,sum = 0;
        while(i <= n/2){
            if(n % i == 0){
                sum += i;
            }
            i++;
        }
        if(sum == n){
            return true;
        }
        return false;
    }
}