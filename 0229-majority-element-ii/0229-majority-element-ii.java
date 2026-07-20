class Solution {

   
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int n = nums.length;
        int x = n / 3;

        Arrays.sort(nums);

        int i = 0;
        int c = 1;

        for (int j = 1; j<n; j++) {

            if (nums[i] == nums[j]) {
                c++;
            } else {
                if (c > x) {
                  ans.add(nums[i]);
                }

                i = j;
                c = 1;
            }
        }
        if (c > x) {
          ans.add(nums[i]);
        }
        return ans;

        
    }
}


