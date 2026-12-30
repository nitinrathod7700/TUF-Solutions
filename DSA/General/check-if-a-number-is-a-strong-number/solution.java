class Solution {
    String isStrongNumber(int n) {
        // Your code goes here
        int temp = n;
        int sum = 0;
        while(temp > 0){
            int last = temp % 10;
            int fact = 1;
            while(last > 0){
                fact = fact * last;
                last--;
            }
            sum = sum + fact;
            temp /= 10;
        }

         if(n == sum) 
        {
        return "Yes";
        }
        return "No";
    }


   
}