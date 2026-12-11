class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> setNums = Arrays.stream(nums).boxed().collect(Collectors.toSet());

        if (setNums.size() != nums.length){
            return true;
        } 
        return false;
    }
}