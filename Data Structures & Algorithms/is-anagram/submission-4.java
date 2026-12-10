class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> count = new HashMap<>();
        Map<Character,Integer> count2 = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            count.put(s.charAt(i),1+count.getOrDefault(s.charAt(i),0));
            // System.out.println("1 "+count.get(s.charAt(i)));
            count2.put(t.charAt(i),1+count2.getOrDefault(t.charAt(i),0));
            // System.out.println("1 "+count.get(t.charAt(i)));

        }
        if(count.equals(count2)){
            return true;
        }
        return false;
    }
}
