class Solution {
    public final int mod=1000000000+7;
    public int countPermutations(int[] complexity) {
        int n=complexity.length;
        long result=1;
        for(int i=1;i<n;i++){
            if(complexity[i]<=complexity[0]){
                return 0;
            }
            result*=i;
            result=result%mod;

        }

return (int)result;


    }
}