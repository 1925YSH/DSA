class Solution {
    public int findLHS(int[] nums) {
        // Arrays.sort(nums);
        // int left=0;
        // int right=1;
        // int result =0;
        // int n = nums.length;

        // while(right<n){
        //     int diff =nums[right]-nums[left];
        //     if(diff == 1){
        //         result=Math.max(result,right-left+1);
        //     }
        //     if(diff <= 1){
        //         right++;
        //     }else{
        //         left++;
        //     }
        // }
        // return result;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each number
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int result = 0;

        // Check consecutive numbers
        for (int num : map.keySet()) {

            if (map.containsKey(num + 1)) {

                int count = map.get(num) + map.get(num + 1);

                result = Math.max(result, count);
            }
        }

        return result;
    }
}