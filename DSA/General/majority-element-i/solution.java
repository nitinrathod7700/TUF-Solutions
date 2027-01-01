class Solution {
    public int majorityElement(int[] nums) {
    Map<Integer , Integer> mp = new HashMap<>();

    for(int value : nums){
        int ele = mp.getOrDefault(value,0) + 1;
        mp.put(value,ele);

        if(ele > nums.length / 2){
            return value;
        }
    }


        // int ele = 0;
        // int count = 0;

        // for(int i=0; i<nums.length; i++){
        //     if(count == 0){
        //         count = 1;
        //         ele = nums[i];
        //     }else if(nums[i] == ele) count++;
        //     else count--;
        // }
        // int cnt = 0;
        // for(int i=0; i<nums.length; i++){
        //     if(nums[i] == ele) cnt++;
        // }
        // if(cnt > nums.length/2) return ele;
        return -1;
    }
}