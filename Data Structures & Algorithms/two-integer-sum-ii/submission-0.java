class Solution {
    public int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++){
            if (Arrays.binarySearch(numbers, i+1, numbers.length, target - numbers[i]) >= 0){
                return new int[]{i+1, Arrays.binarySearch(numbers, i+1, numbers.length, target - numbers[i])+1};
            }
        }
        return new int[]{}; 
    }
}
