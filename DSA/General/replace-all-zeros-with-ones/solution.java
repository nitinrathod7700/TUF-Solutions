class Solution {
    public int replaceZerosWithOnes(int N) {
        // Your code goes here

        if(N == 0) return 1;
        int result = 0;
        int place = 1;
        while(N > 0){
            int last = N % 10;
            if(last == 0){
                last = 1;
            }
            result = result + last * place;

            place = place * 10;
            N = N / 10;
        }
        return result;
    }
}