class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> arr = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num = target-nums[i];
            if(arr.get(num)!=null){
                return new int[]{arr.get(num),i};
            }
            arr.put(nums[i],i);
            // System.out.println(nums[i]+" "+i);

        }
        return null;
    }
}
