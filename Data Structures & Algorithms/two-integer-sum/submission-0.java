class Solution {
    public int[] twoSum(int[] nums, int target) {
        /*
        [3, 4, 7, 5, 6] target = 13
        output:  

        result array 

        Input nums and target
        for index i to length
            for index j + 1 to length - 1
        if index i + index j is equal to target
            add the index of i to the result, add the index of j to the result
            return result
        */
        int[] result = new int[2];

        for (int i = 0; i < nums.length; i++){
            for (int j = i + 1; j < nums.length;  j++){
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }
}
