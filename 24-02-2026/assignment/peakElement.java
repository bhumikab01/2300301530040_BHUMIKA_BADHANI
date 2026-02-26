class Solution {
    public int findPeakElement(int[] nums) {
        int s= 0;
        int e= nums.length-1;
        while(s<e){
            int mid= s+(e-s)/2;
            if(nums[mid]< nums[mid+1]){
                s= mid+1;
            }else{
                e= mid;
            }
        }
        return s;
    }
}
public class peakElement {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {1, 2, 3, 1};
        int peakIndex = sol.findPeakElement(nums);
        System.out.println("Peak element index: " + peakIndex);
    }
}
