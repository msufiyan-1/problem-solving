class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int[] upd = new int[n];
        while(k-->0){
            for(int i=0; i<n; i++){
                upd[i]=nums[i];

                if(i==0){
                    if(nums[i] <= nums[i+1]) upd[i]--;
                }
                else if(i==n-1){
                    if(nums[i] > nums[i-1]) upd[i]++;
                }
                else {
                    if(nums[i] > nums[i-1]) upd[i]++;
                    if(nums[i] <= nums[i+1]) upd[i]--;
                }
            }

            for(int i=0; i<n; i++){
                nums[i]=upd[i];
            }
        }
        return upd;
    }
}