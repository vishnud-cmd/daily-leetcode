class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int left=0;
        int max=0;
        int trues=0,falses=0;
        for(int right=0;right<answerKey.length();right++){
            char ch=answerKey.charAt(right);
            if(ch=='T'){
                trues++;
            }
            else{
                falses++;
            }
            while(Math.min(trues,falses)>k){  // to check the minimum will be grater than k means to move left++
                char c=answerKey.charAt(left++);
                if(c=='T'){
                    trues--;
                }
                else{
                    falses--;
                }
            }
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}