class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int needed = 0;
        int[] res = new int[2];

        for(int i=0;i<nums.length;i++){
            needed = target - nums[i];
            if(!map.containsKey(needed)){
                map.put(nums[i] , i );
            } else {
                res[0] = i;
                res[1] = map.get(needed);
            }
        }
        return res;

    }
}