class Solution {
    public void moveZeroes(int[] nums) {
        //Store no of zero's
        int temp=0;
        for(int val:nums) 
            if(val==0) temp++; 
        System.out.println("zeros: "+temp);

        int ind=0;
        for(int val:nums){
            if(val!=0) nums[ind++]=val;
        }
        for(int i=nums.length-1;i>=nums.length-temp;i--){
            nums[i]=0;
        }

        
    }
}