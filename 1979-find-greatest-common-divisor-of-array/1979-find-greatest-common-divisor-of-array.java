class Solution {
    public int findGCD(int[] nums) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            min=Math.min(min,nums[i]);
        }

        return gcd(max,min);
    }

    int gcd(int a,int b){
        if(b%a==0) return a;
        return gcd(b%a,a);
    }
}