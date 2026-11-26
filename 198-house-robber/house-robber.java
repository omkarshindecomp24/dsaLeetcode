class Solution {
    public int rob(int[] nums) {
        Integer [] idx=new Integer [nums.length];
        if(nums.length==1)return nums[0];
          if(nums.length==2)return Math.max(nums[1],nums[0]);
        

       idx[0]=nums[0];
       idx[1]=Math.max(nums[1],nums[0]);
       for(int i=2;i<nums.length;i++){
          idx[i]=Math.max(idx[i-2]+nums[i],idx[i-1]);
          
       }
      //System.out.println( Arrays.toString(idx));
      return idx[nums.length-1];
    }
}