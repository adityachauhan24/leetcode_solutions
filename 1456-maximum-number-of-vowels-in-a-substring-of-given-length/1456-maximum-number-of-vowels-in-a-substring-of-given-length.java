class Solution {
    public boolean vowel(char ch){
         return ch=='a' || ch=='e' || ch=='o' || ch=='u' || ch=='i' ;
    }
    public int maxVowels(String s, int k) {
        int n=s.length();
        
        int vowelcount=0;
        for(int i=0;i<k;i++){
            if(vowel(s.charAt(i))) vowelcount++;
        }
        int ans=vowelcount;
        for(int i=k;i<n;i++){
            if(vowel(s.charAt(i))) vowelcount++;
            if(vowel(s.charAt(i-k))) vowelcount--;
            ans=Math.max(ans,vowelcount);
        }
        
        return ans;
       
    }
}