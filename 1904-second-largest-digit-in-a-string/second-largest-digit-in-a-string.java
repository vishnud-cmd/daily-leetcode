class Solution {
    public int secondHighest(String s) {
        Set<Integer> set=new HashSet<>();
        int max=-1;
        int prev=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>=65 && ch<=123){
                continue;
            }
            int val=ch-'0';
            if(max<val){
                prev=max;
                max=val;
            }
            else if(val>prev && val<max){
                prev=val;
            }
        }
        return prev;

    }
}