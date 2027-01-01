class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n=nums.length;

        HashMap<Integer,Integer> map=new HashMap<>();

        long result=0l;

        int left=0;
        int right=0;

        Long sum=0l;

        while(right<n){

            sum+=nums[right];

            if(map.containsKey(nums[right])){
                int ind=map.get(nums[right]);
    
                while(left<=ind){
                    sum-=nums[left];
                    map.remove(nums[left]);
                    left++;
                }
                

            }
            map.put(nums[right],right);

            while(right-left+1>k){
                sum-=nums[left];
                map.remove(nums[left]);
                left++;
            }
            

            if(right-left+1==k){
                result=Math.max(result,sum);
            }

            right++;
        }

return result;
    }
}