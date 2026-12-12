class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> lettersS = new HashMap<>();

        for (char c : s.toCharArray()){
            lettersS.put(c, lettersS.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> lettersT = new HashMap<>();

        for (char c : t.toCharArray()){
            lettersT.put(c, lettersT.getOrDefault(c, 0) + 1);
        }

        if (lettersS.equals(lettersT)){
            return true;
        }

        return false;

    }
}
