class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> charSet = new HashSet<>();
        // initialize the character set and then a left and a result var
        int l = 0, res = 0;
        for(int r = 0; r < s.length(); r++) {
            while (charSet.contains(s.charAt(r))) {
                charSet.remove(s.charAt(l));

                l++;
            }
            charSet.add(s.charAt(r)); // we are adding non duplicate elements here
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
