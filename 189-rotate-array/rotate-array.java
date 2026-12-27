class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k=k%n;
        rotate(nums, 0, n-k);
        //System.out.println(Arrays.toString(nums));
        rotate(nums, n-k, n);
        //System.out.println(Arrays.toString(nums));
        rotate(nums, 0, n);
    }
    public static void rotate(int nums[], int start, int end){
        int left = start;
        int right = end-1;
        
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++; right--;
        }
    }
}