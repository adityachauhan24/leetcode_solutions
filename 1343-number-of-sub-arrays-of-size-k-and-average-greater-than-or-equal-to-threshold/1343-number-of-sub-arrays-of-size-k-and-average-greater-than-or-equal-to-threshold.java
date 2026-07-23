class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int i=0,j=k-1,sum=0,c=0;;

        for(int a=0;a<k;a++){
            sum=sum+arr[a];
        }
        i++;
        j++;

        if((sum/k)>=threshold) c++;

        while(j<arr.length){
            sum=sum-arr[i-1]+arr[j];
            if((sum/k)>=threshold) c++;
            i++;j++;
        }
        return c;
    }
}