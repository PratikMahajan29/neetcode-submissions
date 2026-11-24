class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int i = 0;
        int j = numbers.length-1;

        int[] res = new int[2];

        while ( i < j ){
            if(target == numbers[i] + numbers[j]){
                res[0] = i+1;
                res[1] = j+1;

                return res;
            }

            if( target > numbers[i] + numbers[j]){
                i += 1;
            }else{
                j-=1;
            }

            
        }

        return res;

        
    }
}
