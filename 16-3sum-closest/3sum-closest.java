class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int ans=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            int l=i+1,r=nums.length-1;
            int ma=0,mi=0;
            while(l<r){
                int s=nums[i]+nums[l]+nums[r];
                if(Math.abs(s-target) < Math.abs(ans-target)){
                    ans=s;
                }
                if(s==target){
                  return s;
                }
                else  if(s < target){
                l++;
               }
               else{
                r--;
               }
            }
        }
       return ans;
    }
}