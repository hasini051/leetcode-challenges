class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length(),d=0,dp=0;
        for(char c:t.toCharArray()){
            if(dp<n && s.charAt(dp)==c) dp++;
            if(d<n) dp=Math.max(d+1,dp);
            if(d<n && s.charAt(d)==c) d++;
            }
        return dp==n;
    }
}