class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer,Integer> hash = new HashMap<>();
        int diff = 0;

        int[] res = new int[2];

        for(int i = 0; i < nums.length;i++){
            diff = target - nums[i];
            if(hash.containsKey(diff)){
                res[0] = hash.get(diff);
                res[1] = i;
                return res;
            }

            hash.put(nums[i],i);
        }
        return res;
    }   
}
