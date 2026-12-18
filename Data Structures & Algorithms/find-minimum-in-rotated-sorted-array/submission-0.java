class Solution {
    public int findMin(int[] nums) {
        int s = 0;
        int e = nums.length - 1;

        while (s < e) {
            int mid = s + (e - s) / 2;

            // If mid is greater than the rightmost element, 
            // the minimum must be to the right of mid.
            if (nums[mid] > nums[e]) {
                s = mid + 1;
            } 
            // Otherwise, the minimum is at mid or to the left of mid.
            else {
                e = mid;
            }
        }

        // Loop ends when s == e, pointing directly at the minimum.
        return nums[s];
    }
}
