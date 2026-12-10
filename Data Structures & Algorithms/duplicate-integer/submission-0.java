class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> dedup = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        if(dedup.size()!=nums.length){
            return true;
        }
        return false;
    }
}