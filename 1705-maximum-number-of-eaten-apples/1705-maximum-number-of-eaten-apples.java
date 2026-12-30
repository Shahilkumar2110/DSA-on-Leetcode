class Solution {
    public int eatenApples(int[] apples, int[] days) {
        int n=apples.length;

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            return a[1]-b[1];
        });
        int result=0;
        int day=0;

        while(day<n || !pq.isEmpty()){

            if(day<n && apples[day]!=0){
                pq.add(new int[]{apples[day],days[day]+day});
            }
            while(!pq.isEmpty()&&pq.peek()[1]<=day) {
                pq.poll();
            }
            if(!pq.isEmpty()) {
                int[] curr = pq.poll();

                result++;

                if(curr[0] > 1) {
                    pq.add(new int[]{curr[0]-1, curr[1]});
                }
            }
            day++;
        }

        return result;
    }
}