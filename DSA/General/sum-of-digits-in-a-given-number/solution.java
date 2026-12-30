class Solution {
    public int addDigits(int num) {
        //your code goes here
        while(num >= 10){
            int sum = 0;

            while(num > 0){
                int last = num %  10;
                sum += last;
                num /= 10;
            }

            num = sum;
        }

        return num;
    }
}