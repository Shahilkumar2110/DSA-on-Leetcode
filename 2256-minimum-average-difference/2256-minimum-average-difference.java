class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;

        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long[] result={Long.MAX_VALUE,-1};
        long sum=0;

        for(int i=0;i<n;i++){
            sum+=nums[i];
            long first=sum/(i+1);
            long second=i==n-1?0:(total-sum)/(n-i-1);
            long diff=Math.abs(first-second);

            if(result[0]>diff){
                result[0]=diff;
                result[1]=i;
            }

        }

        return (int)result[1];



    }
}