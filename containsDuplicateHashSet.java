import java.util.Arrays;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        // O(1)
        Set<Integer> numeros = new HashSet<Integer>();
        
        for (int i : nums) {
            if (numeros.contains(i)) {
                return true;
            } else {
                numeros.add(i);
            }
        }

        return false;
    }
}