class Solution {
    public int[] searchRange(int[] arr, int target) {
        int f=first(arr,target);
        int s=last(arr,target);
        return new int[]{f,s};
    }


        public static int first(int[] arr,int target ){
            int s=0,e=arr.length-1,ans=-1;

            while(s<=e){
                int mid=s+(e-s)/2;
                if(arr[mid]==target){
                    e=mid-1;
                    ans=mid;
                }else if(arr[mid]>target){
                    e=mid-1;
                }else{
                    s=mid+1;
                }

            }
            return ans;
        }

        public static int last(int[] arr,int target ){
            int s=0,e=arr.length-1,ans=-1;

            while(s<=e){
                int mid=s+(e-s)/2;
                if(arr[mid]==target){
                    s=mid+1;
                    ans=mid;
                }else if(arr[mid]>target){
                    e=mid-1;
                }else{
                    s=mid+1;
                }

            }
            return ans;
        }
    }