class Solution {
    public int minProcessingTime(List<Integer> processorTime, List<Integer> tasks) {
        int n=processorTime.size();

        Collections.sort(processorTime);
        tasks.sort(Collections.reverseOrder());


        int result=0;

        for(int i=0;i<n;i++){
            int count=0;
            int num=processorTime.get(i);

            for(int j=0;j<4;j++){
                count=Math.max(count,tasks.get(4*i+j));
            }
            result=Math.max(result,count+num);
        }

        return result;
    }
}