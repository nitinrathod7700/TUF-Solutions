class Solution {
    public boolean isDivisibleBy9(String s) {
        // Your code goes here

        int sum = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            sum += ch-'0';
        }

        if(sum % 9 == 0) return true;
        return false;
    }
}