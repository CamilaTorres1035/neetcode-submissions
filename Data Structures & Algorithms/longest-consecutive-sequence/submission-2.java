class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 1) {
            return 1;
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        int longSeq = 0;
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i] - 1)) {
                continue;
            }

            int actual = nums[i];
            int seqActual = 1;
            while (map.containsKey(actual + 1)) {
                actual++;
                seqActual++;
            }

            if (seqActual > longSeq) {
                longSeq = seqActual;
            }
        }

        return longSeq;
    }
}
