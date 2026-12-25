class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        //[1,1,1,0,0,1,1]
        int res=0, cur=0;
        for(int val : nums){
            if(val==1){
                cur++;
            }
            else{
                if(res<cur){
                    res=cur;
                }
                cur=0;
                //System.out.println(res);
            }
        }
        if(res<cur) return cur;
        return res;
    }
}