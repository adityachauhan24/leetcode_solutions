class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0,n=nums.length;
        for(int i=1;i<n;i++){
            nums[i]+=nums[i-1];
        }
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<n;i++){
            int ele=nums[i];
            if(ele==k) c++;
            int rem=ele-k;
            if(map.containsKey(rem)) {
                int a=map.get(rem);
                c+=a;
            }
            if(map.containsKey(ele)){
                int x=map.get(ele);
                map.put(ele,x+1);
            }
            else map.put(ele,1);
        }

        return c;
    }
}