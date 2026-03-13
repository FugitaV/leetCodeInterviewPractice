import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
    
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int falta = target - nums[i];
                if(map.containsKey(falta)){
                    return new int[]{map.get(falta), i};
                }else{
                    map.put(nums[i], i);
                }
        }
        return null;
    }
}