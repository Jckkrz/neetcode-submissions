class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        if len(s) < 1:
            return 0
        if len(s) == 1:
            return 1

        left = 0
        right = 0
        count = 0;
        seen = set()

        while right < len(s):
            while s[right] in seen:
                seen.remove(s[left])
                left+=1

            seen.add(s[right])
            if (right - left + 1) > count:
                count = right - left + 1
        
            right+=1

        return count
        