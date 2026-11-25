class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int[] res = new int[k];
        HashMap<Integer,Integer> freq = new HashMap<>();

        for(int num : nums){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];
        for( int i = 0; i < bucket.length ; i++){
            bucket[i] = new ArrayList<>();
        }

        for( int i : freq.keySet()){
            bucket[freq.get(i)].add(i);
        }
        List<Integer> temp = new ArrayList<>();
        for(int i = bucket.length - 1;i >= 0;i--){
            List<Integer> list = bucket[i];
            for(int j : list){
                temp.add(j);
            }
        }

        while(k-- > 0){
            res[k] = temp.get(k);
        }

        return res;
        
    }
}
