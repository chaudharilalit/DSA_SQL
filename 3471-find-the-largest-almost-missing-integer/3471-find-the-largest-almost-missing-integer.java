
class Solution {
    public int largestInteger(int[] nums, int k) {

        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int max = -1;

        if(k == 1) {
            for(int key : map.keySet()) {
                if(map.get(key) == 1) {
                    max = Math.max(max, key);
                }
            }
            return max;
        }

        
        if(k == n) {
            for(int num : nums) {
                max = Math.max(max, num);
            }
            return max;
        }

       

        if(map.get(nums[0]) == 1) {
            max = Math.max(max, nums[0]);
        }

        if(map.get(nums[n - 1]) == 1) {
            max = Math.max(max, nums[n - 1]);
        }

        return max;
    }
}
