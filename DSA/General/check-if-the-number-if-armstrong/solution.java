class Solution {
    public boolean isArmstrong(int n) {
        int sum = 0;
        int temp = n;
        int count=0;

       for(int i=n; i>0; i/=10){
        count++;
       }
       
       for(int i = 0; i<count; i++){
        int last = temp % 10;
        sum = sum + (int)Math.pow(last,count);
        temp /= 10;
       }

       if(n == sum) return true;
       return false;
    }
}