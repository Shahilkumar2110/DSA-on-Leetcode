class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;

        int first=-1;
        int second=-1;

        for(int i=0;i<2;i++){

            if(i==0){
                first=edges[i][0];
                second=edges[i][1];
            }else{
                if(first==edges[i][0] || first==edges[i][1]){
                    return first;
                }else{
                    return second;
                }
            }

        }
        return first;
    }
}