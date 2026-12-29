class Solution {
    public int minLights(int[] lights) {
        ArrayList<int[]> pair=new ArrayList<>();
        int n=lights.length;
        

        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                pair.add(new int[]{Math.max(0,i-lights[i]),Math.min(n-1,i+lights[i])});
            }
        }

        Collections.sort(pair,(a,b)->{
            if(a[0]!=b[0]){
                return a[0]-b[0];
            }
            return a[1]-b[1];
        });
        int first=0;
        int second=0;
        
        int result=0;
        int count=0;
        
        if(pair.size()!=0){
            first=pair.get(0)[0];
            second=pair.get(0)[1];
            count=first-0;
            result+=((count+2)/3);
            count=0;
        }else{
            return (n+2)/3;
        }
        
        for(int i=1;i<pair.size();i++){
            int first2=pair.get(i)[0];
            int second2=pair.get(i)[1];
            if(second>first2){
                second=Math.max(second,second2);
            }else{
                count=first2-second-1;
                result+=((count+2)/3);
                count=0;
                first=first2;;
                second=second2;
            }
            
        }
        if(second!=n-1){
            count=n-second-1;
            result+=((count+2)/3);
        }
        return result;
        
    }
}