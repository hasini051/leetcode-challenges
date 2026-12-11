class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> im=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            im.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int ov=operations[i][0];
            int nv=operations[i][1];
            int indx=im.get(ov);
            nums[indx]=nv;
            im.remove(ov);
            im.put(nv,indx);
        }
        return nums;
    }
}