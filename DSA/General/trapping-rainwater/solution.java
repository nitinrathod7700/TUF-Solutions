class Solution {
    public int trap(int[] height) {
       int[] leftmax = new int[height.length];
       int[] rightmax = new int[height.length];

       leftmax[0] = 0;
       rightmax[height.length-1] = 0;
       for(int i=1; i<leftmax.length; i++){
        leftmax[i] = Math.max(leftmax[i-1], height[i-1]);
       }

       for(int i=height.length-2; i>=0; i--){
        rightmax[i] = Math.max(rightmax[i+1],height[i+1]);
       }

       int water = 0;
       for(int i=0; i<height.length; i++){
        int minHeight = Math.min(leftmax[i],rightmax[i]);
        if(minHeight - height[i] > 0){
            water += minHeight - height[i];
        }
       }
       return water;
    }
}
