class Solution {
    public boolean hasDuplicate(int[] nums) {

        if(nums.length == 0 ){
            return false;
        }

        Arrays.sort(nums);
        int prev = nums[0];
        int count = 0;
        for(int i=1;i<nums.length;i++){

            if(nums[i] == prev){
                count ++;
                
            }

            prev = nums[i];
        }

        if(count >= 1){
            return true;
        }else  return false;
        
    }
}