class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> setNums = new HashSet<>();

        for (int i = 0; i < nums.length; i++){
            if (!setNums.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}