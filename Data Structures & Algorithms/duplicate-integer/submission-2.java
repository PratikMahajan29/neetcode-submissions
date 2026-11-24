class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashMap<Integer,Integer> hash = new HashMap<>();

        for(int i = 0; i < nums.length ; i++){
            if(hash.containsValue(nums[i])){
                return true;
            }

            hash.put(i,nums[i]);
        }

        return false;
        
    }
}