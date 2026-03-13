class Solution {
    public int singleNumber(int[] nums) {
        
        for(int i = 0; i < nums.length; i++){
            int count = 0;
            for(int x = 0; x < nums.length; x++){
                if(nums[i] == nums[x]){
                    count++;
                }
            }
            if(count == 1){
                return nums[i];
            }
        }

    return -1;
    }
}