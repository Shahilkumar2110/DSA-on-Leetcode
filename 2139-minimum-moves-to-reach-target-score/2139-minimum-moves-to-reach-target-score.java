class Solution {
    public int minMoves(int target, int maxDoubles) {
        if(target==1)return 0;
        int result=0;

        for(int i=0;i<maxDoubles;i++){
            if(target!=1){
                if(target%2==0){
                    target/=2;
                    result++;
                }else{
                    target--;
                    target/=2;
                    result+=2;
                }
            }else{
                return result;
            }
        }

        if(target==1){
            return result;
        }
        return result+target-1;
    }
}