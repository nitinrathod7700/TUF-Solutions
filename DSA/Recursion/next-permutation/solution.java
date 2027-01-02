class Solution {
    public void nextPermutation(int[] nums) {
        // Your code goes here
        int n = nums.length;
        //step 1 find the pivot
        int pivot = -1;
        for(int i=n-2; i>=0; i--){
            if(nums[i] < nums[i+1]){
                pivot = i;
                break;
            }
        }

        if(pivot == -1){
            int i = 0, j=n-1;
            while(i<j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j--;
            }
            return;
        }

        //step 2 the largest element
        for(int i=n-1; i>pivot; i--){
            if(nums[i] > nums[pivot]){
                int temp = nums[i];
                nums[i] = nums[pivot];
                nums[pivot]= temp;
                break;
            }
        }

        //reverse from pivot + 1 to n-1
        int i=pivot+1, j=n-1;
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
}