class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        List<Integer> lst = new ArrayList<>();
        for(int cur : nums){
            boolean placed = false;
            // check if val is already present in lst
            for(int val : lst){
                if(val==cur){
                    placed = true;
                    break;
                }
            }
            if(!placed) lst.add(cur);
        }
        for(int i=0;i<n;i++) nums[i]=0;
        for(int i=0;i<lst.size();i++) nums[i]=lst.get(i);
        return lst.size();
    }
}