class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int low=0;
        int high=n;
        int mid=low+(high-low)/2;
        return nums[mid];

    }
}