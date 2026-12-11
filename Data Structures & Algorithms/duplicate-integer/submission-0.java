class Solution {
    public boolean hasDuplicate(int[] nums) {
        List<Integer> lista = new ArrayList<>();

        for (int i = 0; i < nums.length; i++){
            if (!lista.contains(nums[i])){
                lista.add(nums[i]);
            } else {
                return true;
            }
        }
        return false;
    }
}