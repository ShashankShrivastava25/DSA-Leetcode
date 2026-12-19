import java.util.Arrays;
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int minDiff=Integer.MAX_VALUE;
        int closestSum=0;

        for(int i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                int diff=Math.abs(sum-target);
                if(minDiff>diff){
                    closestSum=sum;
                    minDiff=diff;
                }
                if(sum<target){
                    j++;
                }else if(sum>target){
                    k--;
                }else{
                    return closestSum;
                }
            }
        }
        return closestSum;
    }
}