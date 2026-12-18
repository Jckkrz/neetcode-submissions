class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0){return new ArrayList<>();}
        if(strs.length == 1){
            return List.of(List.of(strs[0]));
        }

        boolean[] visited = new boolean[strs.length];
        List<List<String>> answer = new ArrayList<>();

       for (int i = 0; i < strs.length; i++){
        if(visited[i] == false){
            List<String> current = new ArrayList<>();
            current.add(strs[i]);
            visited[i] = true;
            for(int j = i+1; j < strs.length; j++){
                if(visited[j] == false && isAnagram(strs[i], strs[j])){
                    current.add(strs[j]);
                    visited[j] = true;
                }
            }
            answer.add(current);
        }
       }

       return answer;
    }

    public boolean isAnagram(String target, String current){
        if(target.length() != current.length()){
            return false;
        }
        int[] frequency = new int[26];
        for(int i = 0; i < target.length(); i++){
            frequency[target.charAt(i) - 'a'] ++;
            frequency[current.charAt(i) - 'a'] --;
        }

        for(int i = 0; i < 26; i++){
            if(frequency[i] != 0){
                return false;
            }
        }

        return true;
    }
}
