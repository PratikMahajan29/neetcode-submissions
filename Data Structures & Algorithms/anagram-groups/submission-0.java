class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>> hash = new HashMap<>();

        for(String s : strs){
            int [] count = new int[26];
            for(char c : s.toCharArray()){
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int i : count){
                sb.append("#");
                sb.append(i);
            }

            String key = sb.toString();

            hash.computeIfAbsent(key, k -> new ArrayList<>()).add(s);

        }

        return new ArrayList<>(hash.values());

    }
}
