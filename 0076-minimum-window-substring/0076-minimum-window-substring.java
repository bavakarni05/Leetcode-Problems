class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<t.length();i++){
            hm.put(t.charAt(i),hm.getOrDefault(t.charAt(i),0)+1);
        }
        int left=0;
        int count=0;
        int min=Integer.MAX_VALUE;
        int start=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)-1);
                if(hm.get(ch)>=0){
                    count++;
                }
            }
            while(count==t.length()){
                if(right-left+1<min){
                    min=right-left+1;
                    start=left;
                }
                char leftChar=s.charAt(left);
                if(hm.containsKey(leftChar)){
                    hm.put(leftChar,hm.get(leftChar)+1);
                    if(hm.get(leftChar)>0){
                        count--;
                    }
                }
                left++;
            }
        }
        if(min==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+min);
    }
}