class Solution {
public:
    int search(vector<int>& nums, int target) {
        int pivotindex=pivot(nums);
        if((nums[pivotindex]<=target)&&(nums[nums.size()-1]>=target)){
            return Binary(nums,pivotindex,nums.size()-1,target);
        }else{
            return Binary(nums,0,pivotindex-1,target);
        }
        
    }

private:
    int Binary(vector<int>& nums,int a, int b, int target){
        int s=a;
        int e=b;
        
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]>target){
                e=mid-1;
            }else{
                s=mid+1;
            }
            
        }
        
        return -1;
    }

    int pivot(vector<int>& nums){
        int s=0;
        int e=nums.size()-1;
        
        while(s<e){
            int mid=s+(e-s)/2;
            if(nums[0]<=nums[mid]){
            s=mid+1;
            }else{
                e=mid;
            }
            

        }
        return s; 
    }
};