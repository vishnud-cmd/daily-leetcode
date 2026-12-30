class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> mp=new HashMap<>();
        for(String str:arr){
            mp.put(str,mp.getOrDefault(str,0)+1);
        }
        List<String> res=new ArrayList<>();
        for(String str:arr){
            if(mp.get(str)==1){
                res.add(str);
                System.out.println(str);
            }
        }
        if(res.size()>k-1){
            return res.get(k-1);
        }
        return "";
    }
}