class Solution {
    public boolean isPalindrome(String s) {
        s=s.toUpperCase();
        int right= s.length()-1;
        int left =0;
        while(right>=left){
                                    System.out.println("updated "+s.charAt(right)+" "+s.charAt(left)+" "+right+ " "+left);

            Character r = s.charAt(right);
            Character l = s.charAt(left);

            if(!Character.isLetterOrDigit(l)){
                left++;
                continue;
            }
            if(!Character.isLetterOrDigit(r)){
                right--;
                continue;
            }
            if(!r.equals(l)){
                // System.out.println(r+" "+l+" "+right+ " "+left);
                return false;
            }
            System.out.println(r+" "+l+" "+right+ " "+left);
            left++;
            right--;

        }
        return true;
    }
}
