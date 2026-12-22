class Solution {
    public int minDeletion(String s, int k) {
       Map<Character, Integer> map = new HashMap<>();
       for(char c : s.toCharArray()){
            map.put(c , map.getOrDefault(c, 0) + 1);
       }

        List<Integer> frequencies = new ArrayList<>(map.values());
        
        frequencies.sort(Collections.reverseOrder());

        int count = 0;
        
        for (int i = k; i < frequencies.size(); i++) {
            count += frequencies.get(i);
        }
        
        return count;
    }
}