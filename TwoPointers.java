public class TwoPointers {
    public int MaxSumSubArrayofSizeK(int[] nums, int k) {
        int sum = 0;
        int maxsum = 0;
        int i = 0, j = 0;
        while (j < nums.length) {
            sum = sum + nums[j];
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                maxsum = Math.max(sum, maxsum);

                sum = sum - nums[i];
                i++;
                j++;
            }
        }
        return maxsum;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 1, 5, 1, 3, 2 };
        int k = 3;
        TwoPointers obj = new TwoPointers();
        System.out.println(obj.MaxSumSubArrayofSizeK(nums, k));
    }
}
