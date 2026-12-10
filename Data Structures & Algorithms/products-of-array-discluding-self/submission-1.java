class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int[] result =nums;
        int zerocount=0;
        // List<Integer> result = new ArrayList<>();
        for(int num:nums){
            if (num==0) {
                zerocount++;
                continue;
            }
            prod=prod*num;
        }
        // System.out.println(prod);
        for(int i=0;i<nums.length;i++){
            // System.out.println(nums[i]);
            if(zerocount>1){
                result[i]=0;
            }
            else if(nums[i]==0){
                result[i]=prod;
                // System.out.println(" prod" +prod);
            }
            else if(zerocount==1){
                result[i]=0;
            }
            else{
            result[i]=(prod/nums[i]);
            }
        }
        return result;
    }
}  
