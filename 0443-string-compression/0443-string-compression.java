class Solution {
    public int compress(char[] chars) {
        int i=0;
        int j=0;
        int k=0;
        if(chars.length==1) return 1;
        while(j<chars.length){
            while(j<chars.length && chars[i]==chars[j]){
                j++;
            }
            int c=j-i;
            chars[k++] = chars[i];
            if(c>1){
                String cnt = ""+c;
                for(char ch : cnt.toCharArray()){
                    chars[k++] = ch;
                }
            }
            i=j;
        }  
        return k;   
    }
}