class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int currentsum=0;
        int maxsum=0;
        //the for loop start from index 0 to k=4 
        for(int i=0;i<k;i++){
            //to know first window sum 1+12+-5+-6=2
            currentsum=currentsum+nums[i];
        }
       // the maxsum will store the value of currentsum
        maxsum=currentsum;
        //this for loop helps to calcualte remaining array without sliding
        for(int i=k;i<nums.length;i++){
            //it will calculate the currentsum+nums[i]-nums[i-k]
         currentsum = currentsum+nums[i]-nums[i-k];
         //the max sum will choose the highest value
         maxsum=Math.max(currentsum,maxsum);
        }
       // we want the avg so divide it
        return (double)maxsum/k;
    }
}