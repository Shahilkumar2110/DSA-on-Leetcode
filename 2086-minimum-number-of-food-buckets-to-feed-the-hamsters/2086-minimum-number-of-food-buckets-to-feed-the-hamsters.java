class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();

        int result=0;
        int last=-1;


        for(int i=0;i<n;i++){
            char ch=hamsters.charAt(i);

            if(ch=='H'){
                char left=i==0?'H':hamsters.charAt(i-1);
                char right=i==n-1?'H':hamsters.charAt(i+1);

                if(left=='H'&& right=='H'){
                    return -1;
                }else if(left=='.'&& right=='.'){
                    if(last!=i-1){
                        result++;
                        last=i+1;
                    }
                }else if(left=='.'){
                    if(last!=i-1){
                        result++;
                        last=i-1;
                    }
                }else{
                    result++;
                    last=i+1;
                }
            }

        }
        return result;
    }
}