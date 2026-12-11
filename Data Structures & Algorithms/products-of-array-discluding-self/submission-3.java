class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        // System.out.println(Arrays.toString(result));
        Arrays.fill(result,1);
        int prefixprod=1;
        int suffixprod=1;
        for(int i=0;i<nums.length-1;i++){

                prefixprod*=nums[i];
            result[i+1]*=prefixprod;
            suffixprod *=nums[nums.length-i-1];
            result[nums.length-i-2]*=suffixprod;
            // System.out.println(Arrays.toString(result)+ " "+i+" "+nums[i]);
        }
        return result;
    }
}  
