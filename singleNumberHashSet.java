class Solution {
    public int singleNumber(int[] nums) {
        
        Set<Integer> contador = new HashSet<>();

        for(int i : nums){
            if(contador.contains(i)){
                contador.remove(i);
            }else{
                contador.add(i);
            }
        }
        for (int num : contador) {
            return num;
        }

        return -1;
    }
}