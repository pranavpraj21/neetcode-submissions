class Solution {
    public boolean isPalindrome(String s) {
        String upped = s.toUpperCase();
        String asc="";
        String dsc="";
        for(int i=0;i<s.length();i++){
            if((s.charAt(i)>='a'&&s.charAt(i)<='z' )||(s.charAt(i)>='A'&&s.charAt(i)<='Z')||(s.charAt(i)>='0'&&s.charAt(i)<='9')  ){
                asc=asc+upped.charAt(i);
            }
        }
        System.out.println(asc);
        if(asc.equals(new StringBuilder(asc).reverse().toString())){
            return true;
        }
        return false;
    }
}
