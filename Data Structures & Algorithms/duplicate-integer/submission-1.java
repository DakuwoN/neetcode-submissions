class Solution {
    public boolean hasDuplicate(int[] nums) {
       
        HashSet<Integer> seen = new HashSet<>();

        for (int value : nums) {
            if (!seen.add(value))
                return true;
        }
        return false;
        
        
    }
}