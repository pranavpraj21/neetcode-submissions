class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs){
            sb.append(str.length()+"$"+str);
        }
        // System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
            System.out.println(str);
            int counter=0;
            int size;
            List<String> result = new ArrayList<>();
            while(counter<str.length()){
                int numberEnd = str.indexOf("$",counter);
                // System.out.println("number "+numberEnd);
                size=Integer.parseInt(str.substring(counter,numberEnd));
                System.out.println(size);
                // size = str.charAt(counter)-'0';
                // System.out.println(size+" "+numberEnd);
                result.add(str.substring(numberEnd+1,numberEnd+size+1));
                // System.out.println("string "+result);
                counter=numberEnd+size+1;
            }
            return result;
    }
}
