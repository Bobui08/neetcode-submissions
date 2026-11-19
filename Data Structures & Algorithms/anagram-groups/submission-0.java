class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groups = new ArrayList<>();

        boolean[] visited = new boolean[strs.length];

        for(int i = 0; i < strs.length; i++) {
            if(visited[i]) {
                continue;
            }

            List<String> group = new ArrayList<>();
            group.add(strs[i]);

            visited[i] = true;

            for(int j = i+1; j < strs.length; j++) {
                if(visited[j]) {
                    continue;
                }

                if(strs[i].length() != strs[j].length()) {
                    continue;
                };

                boolean[] used = new boolean[strs[j].length()];
                boolean isAnagram = true;

                for(int k=0; k < strs[i].length(); k++) {
                    char c1 = strs[i].charAt(k);
                    boolean found = false;

                    for(int m =0; m<strs[j].length(); m++) {

                        if(c1 == strs[j].charAt(m) && used[m] == false) {
                            used[m] = true;
                            found = true;
                            break;
                        }
                    }

                    if(found == false) {
                        isAnagram = false;
                        break;
                    }
                }
                
                if (isAnagram == true) {
                    group.add(strs[j]);
                    visited[j] = true;
                }
            }
            groups.add(group);
        }

        return groups;
    }
}
