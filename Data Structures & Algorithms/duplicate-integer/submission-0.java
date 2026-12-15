class Solution {
    public boolean hasDuplicate(int[] nums) {
        /*
        {1}
        if value is not in set add it
            r

        */
        HashSet<Integer> seen = new HashSet<>();

        for (int value : nums) {
            if (!seen.add(value))
                return true;
        }
        return false;
        
        
    }
}