class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            map.put(current, map.getOrDefault(current, 0) + 1);
        }

        for(int j = 0; j < t.length(); j++) {
            char current2 = t.charAt(j);
            int remaining = map.getOrDefault(current2, 0);
            
            if (remaining <= 0)
                return false;
            else {
                map.put(current2, remaining - 1);
            }
        }
        return true;
    }
}
