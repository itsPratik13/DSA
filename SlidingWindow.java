import java.util.*;

public class SlidingWindow {

    // ----------------------------------------------
    // 1. Function to find maximum sum of any subarray of size k
    // ----------------------------------------------
    public static int MaxSubArraySum(int[] nums, int k) {
        int i = 0, j = 0; // Sliding window pointers
        int maxsum = Integer.MIN_VALUE; // Track max sum
        int sum = 0; // Current window sum

        while (j < nums.length) {
            // Add current element to the sum
            sum += nums[j];

            // If window size is less than k, just move the window forward
            if (j - i + 1 < k) {
                j++;
            }
            // When window size hits k
            else if (j - i + 1 == k) {
                // Update maximum sum if current sum is greater
                maxsum = Math.max(maxsum, sum);

                // Slide the window: remove element at i from sum
                sum -= nums[i];

                // Move both pointers ahead
                i++;
                j++;
            }
        }

        return maxsum;
    }

    // ----------------------------------------------
    // 2. Function to find the first negative number in every window of size k
    // ----------------------------------------------
    public static List<Integer> FirstNegativeNum(int[] nums, int k) {
        List<Integer> list = new ArrayList<>(); // Stores result
        Queue<Integer> q = new LinkedList<>(); // To track negative numbers in current window

        int i = 0, j = 0; // Sliding window pointers

        while (j < nums.length) {
            // If current element is negative, add to the queue
            if (nums[j] < 0) {
                q.offer(nums[j]);
            }

            // Expand the window until size is less than k
            if (j - i + 1 < k) {
                j++;
            }
            // When window size reaches k
            else if (j - i + 1 == k) {
                // Add first negative number to result or 0 if none
                if (q.isEmpty()) {
                    list.add(0);
                } else {
                    list.add(q.peek());

                    // If the outgoing element is the same as the front of the queue, remove it
                    if (nums[i] == q.peek()) {
                        q.poll();
                    }
                }

                // Slide the window forward
                i++;
                j++;
            }
        }

        return list;
    }

    public static int countAnagramOccurences(String text, String pattern) {
        Map<Character, Integer> map = new HashMap<>();
        int k = pattern.length();

        // Build frequency map from pattern
        for (char c : pattern.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int distinctelements = map.size(); // count of distinct elem
        int count = 0, i = 0, j = 0;

        while (j < text.length()) {
            char ch = text.charAt(j);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1); // decrement the freq
                if (map.get(ch) == 0) { // if frequency is 0 then r
                    distinctelements--;
                }
            }

            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                if (distinctelements == 0) {
                    count++;
                }

                // Slide the window
                char removedleft = text.charAt(i);
                if (map.containsKey(removedleft)) {
                    if (map.get(removedleft) == 0) {
                        distinctelements++; // restore distinct count
                    }
                    map.put(removedleft, map.get(removedleft) + 1);
                }

                i++;
                j++;
            }
        }

        return count;
    }

    public int MaximumSubArraySum(int[] nums, int k) {
        int maxsum = 0, currsum = 0;
        int i = 0, j = 0;
        while (j < nums.length) {
            currsum = currsum + nums[j];
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                maxsum = Math.max(maxsum, currsum);
                currsum = currsum - nums[i];
                i++;
                j++;

            }

        }
        return maxsum;
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (k <= 0) {
            return new int[0];
        }

        List<Integer> list = new ArrayList<>();
        Deque<Integer> dq = new LinkedList<>();

        int i = 0, j = 0;
        while (j < nums.length) {
            // Remove smaller elements from back
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[j]) {
                dq.pollLast();
            }

            // Add current index j, NOT i
            dq.offerLast(j);

            // Check window size
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                // Add max of current window to result
                list.add(nums[dq.peekFirst()]);

                // Remove the index going out of window
                if (!dq.isEmpty() && dq.peekFirst() == i) {
                    dq.pollFirst();
                }

                // Slide window
                i++;
                j++;
            }
        }

        // Convert list to array
        int[] ans = new int[list.size()];
        for (int index = 0; index < list.size(); index++) {
            ans[index] = list.get(index);
        }
        return ans;
    }

    public int longestSubstringWithExactlyKDistinct(String s, int k) {
        int i = 0, maxlen = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        if (k < 0 || k > s.length()) {
            return 0;
        }
        for (int j = 0; j < s.length(); j++) {
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // If we have more than k distinct characters, shrink the window
            while (map.size() > k) {
                char leftchar = s.charAt(i);
                map.put(leftchar, map.get(leftchar) - 1);
                if (map.get(leftchar) == 0) {
                    map.remove(leftchar);
                }
                i++;
            }
            if (map.size() == k) {
                maxlen = Math.max(maxlen, j - i + 1);
            }

           
        }

        return maxlen;
    }

    public static void main(String[] args) {
        int[] arr = { 12, -1, -7, 8, -15, 30, 16, 28 };
        int k = 3;

        List<Integer> list = FirstNegativeNum(arr, k);
        System.out.println("First negative in each window of size " + k + ": " + list);

        int maxSum = MaxSubArraySum(arr, k);
        System.out.println("Max subarray sum of size " + k + ": " + maxSum);
        String text = "forxxorfxdofr";
        String pattern = "for";
        int result = countAnagramOccurences(text, pattern);
        System.out.println("Anagrams are: " + result);
    }
}
