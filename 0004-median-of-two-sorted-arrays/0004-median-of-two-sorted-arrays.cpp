class Solution {
public:
    double findMedianSortedArrays(vector<int>& nums1, vector<int>& nums2) {
        vector<int> nums;
        int i=0;
        int j=0;
        while(i<nums1.size() && j<nums2.size()){
            if(nums1[i]<nums2[j]){
                nums.push_back(nums1[i++]);
            }else{
                nums.push_back(nums2[j++]);
            }
        }
        while(i<nums1.size()){
            nums.push_back(nums1[i++]);
        }
        while(j<nums2.size()){
            nums.push_back(nums2[j++]);
        }

        int mid = nums.size()/2;
        if(nums.size() %2 != 0){
            return nums[mid];
        }else{
            return (double(nums[mid]+nums[mid-1]))/2;
        }

    }
};