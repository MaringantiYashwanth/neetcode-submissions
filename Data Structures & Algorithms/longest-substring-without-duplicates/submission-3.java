class Solution {
    public int lengthOfLongestSubstring(String s) {
        int k = 0,i=0;
        int maxLength = 0;
        // String h = "";
        while(i<s.length()){
            if(s.substring(k,i).contains(String.valueOf(s.charAt(i)))){
                k += s.substring(k,i).indexOf(s.charAt(i))+1;
            }
        
            // s.substring(k,i);
            // System.out.println(k + " "+ i);
            maxLength = Math.max(maxLength, i - k + 1);
            i++;
        }
        return maxLength;
    }
    
}
