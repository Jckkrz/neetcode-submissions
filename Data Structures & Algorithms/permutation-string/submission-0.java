class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()){
            return false;
        }

        int[] target = new int[26];
        for(int i = 0; i < s1.length(); i++){
            target[s1.charAt(i) - 'a'] += 1;
        }
        int[] current = new int[26];
        for(int i = 0; i < s1.length(); i++){
            current[s2.charAt(i) - 'a'] += 1;
        }
        if (Arrays.equals(current, target)){
            return true;
        }

        
        int left = 0;
        int right = s1.length();
        while(right < s2.length()){
             current[s2.charAt(right) - 'a'] += 1;
             current[s2.charAt(left) -'a'] -= 1;
             left++;
             right++;
            if (Arrays.equals(current, target)){
            return true;
        }
        }


        return false;
    }
}
