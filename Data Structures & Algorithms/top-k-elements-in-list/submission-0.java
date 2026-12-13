class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frecuency = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            frecuency.put(nums[i], frecuency.getOrDefault(nums[i], 0) +1);
        }

        int[] topK = frecuency.entrySet().stream()
                    .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                    .limit(k)
                    .map(Map.Entry::getKey)
                    .toList()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
        
        return topK;
    }
}
