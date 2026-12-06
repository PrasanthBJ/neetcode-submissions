class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        // for(int i = 0; i < n; i++){
        //     for(int j = i + 1; j < n; j++){
        //         if(nums[i] == nums[j])
        //             return true;
        //     }
        // }
        // return false;
        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int num : nums){
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }
        // for(Map.Entry<Integer, Integer> entry : map.entrySet()){
        //     if(entry.getValue() > 1)
        //         return true;
        // }
        // return false;
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(set.contains(num))
                return true;
            set.add(num);
        }
        return false;
    }
}