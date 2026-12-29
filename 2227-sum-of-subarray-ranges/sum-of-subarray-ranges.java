class Solution {
    public long subArrayRanges(int[] nums) {

        int[] pge = new int[nums.length];
        int[] pse = new int[nums.length];
        int[] nge = new int[nums.length];
        int[] nse = new int[nums.length];
        makepge(nums, pge);
        makepse(nums, pse);
        makenge(nums, nge);

        makense(nums, nse);
      //  System.out.println(Arrays.toString(pge) + " " + Arrays.toString(pse));
     //   System.out.println(Arrays.toString(nge) + " " + Arrays.toString(nse));
        long maxcontr=0,mincontr=0;
        for(int i=0;i<nums.length;i++){
            maxcontr+=(long)nums[i]*((i-pge[i])*(nge[i]-i));
           mincontr+=(long)nums[i]*((i-pse[i])*(nse[i]-i));

    }
    return maxcontr-mincontr;
    }

    void makepge(int nums[], int[] min) {
        Stack<Integer> st = new Stack<>();

        int j = 0;
        while (j < nums.length) {

            while (!st.isEmpty() && nums[st.peek()]< nums[j]) {
                st.pop();

            }
            if (st.isEmpty()) {
                min[j] = -1;
            } else
                min[j] = st.peek();
            st.push(j);
            j++;

        }

    }

    void makepse(int nums[],int[] min){
            Stack<Integer> st=new Stack<>();

           int j=0;
           while(j<nums.length){

             while(!st.isEmpty() && nums[st.peek()]>nums[j]){
                st.pop();

             }
             if(st.isEmpty()){
                    min[j]=-1;
             }else min[j]=st.peek();
             st.push(j);
             j++;

           }
    }

   void makenge(int nums[],int[] min){
           Stack<Integer> st=new Stack<>();

           int j=nums.length-1;
           while(j>-1){

             while(!st.isEmpty() && nums[st.peek()]<=nums[j]){
                st.pop();

             }
             if(st.isEmpty()){
                    min[j]= nums.length;
             }else min[j]=st.peek();
             st.push(j);
             j--;

           }
   }

    void makense(int nums[], int[] min) {
        Stack<Integer> st = new Stack<>();

        int j = nums.length - 1;
        while (j > -1) {

            while (!st.isEmpty() && nums[st.peek()] >= nums[j]) {
                st.pop();

            }
            if (st.isEmpty()) {
                min[j] = nums.length;
            } else
                min[j] = st.peek();
            st.push(j);
            j--;

        }

    }
}