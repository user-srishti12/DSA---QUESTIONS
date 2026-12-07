class Solution {
    public int thirdMax(int[] nums) {
    int n= nums.length;
    long max=Long.MIN_VALUE;
    long sec_max=Long.MIN_VALUE;
    long third_max=Long.MIN_VALUE;
    for(int i=0;i<n;i++){
        if(nums[i]>max){
            max=nums[i];
        }
    }
    for(int j=0;j<n;j++){
        if(nums[j]>sec_max && nums[j]<max){
            sec_max=nums[j];
        }
    }
    for(int k=0;k<n;k++){
        if(nums[k]>third_max && nums[k]<sec_max && nums[k]<max){
            third_max=nums[k];
           
        }
    }
    if (third_max == Long.MIN_VALUE) return (int) max;
return (int) third_max;
    
    }
}