class Solution {
    public int minimumBuckets(String hamsters) {
        char ham[]=hamsters.toCharArray();
        int b=0;
        for(int i=0;i<ham.length;i++){
            if(ham[i]=='H'){
                if(i>0 && ham[i-1]=='B') continue;
                else if(i < ham.length-1 && ham[i+1]=='.') {
                    ham[i+1]='B';
                    b++;
                }
                else if(i>0 && ham[i-1]=='.') {
                        ham[i-1]='B';
                        b++;
                }
                else return -1;
            }
            
        }
        return b;
    }
}