class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> arr = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        System.out.println(arr.toString());
        int maxLength=0;
        for(Integer i: arr){
            // System.out.println(i);
            if (!arr.contains(i-1)){
                int length=1;
                while(arr.contains(i+length)){
                    length++;
                }
                if(maxLength<length) maxLength = length;
            }

        }
        return maxLength;
    }
}
