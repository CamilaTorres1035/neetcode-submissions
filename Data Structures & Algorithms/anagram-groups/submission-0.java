class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> strings = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            
            strings.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(strings.values());
    }
}
