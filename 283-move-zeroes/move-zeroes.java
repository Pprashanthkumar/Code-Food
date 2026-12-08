class Solution {
    public void moveZeroes(int[] nums) {
        //Store no of zero's
    
        int ind=0;
        for(int val:nums){
            if(val!=0) nums[ind++]=val;
        }
        while(ind<nums.length){
            nums[ind++]=0;
        }

        
    }
}