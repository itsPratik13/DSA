import java.util.*;

class Pair {
    int num;
    int diff;

    Pair(int diff, int num) {
        this.num = num;
        this.diff = diff;
    }
}

class Heaps {

    // use PriorityQueue
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            minheap.offer(nums[i]);
            if (minheap.size() > k) {
                minheap.poll();
            }
        }
        return minheap.peek();
    }

    public int findKthSmallest(int[] nums, int k) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < nums.length; i++) {
            maxheap.offer(nums[i]);
            if (maxheap.size() > k) {
                maxheap.poll();
            }

        }
        return maxheap.peek();

    }

    public void ReturnKLargestElements(int[] nums, int k) {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            minheap.offer(nums[i]);
            if (minheap.size() > k) {
                System.out.println(minheap.poll());
                ;
            }
        }
        while (!minheap.isEmpty()) {
            System.out.print(minheap.poll() + " ");
        }

    }

    public void KSortedArray(int[] nums, int k) { // aka Nearly Sorted
        /* value ki new index=original index + k / original index-k */
        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            minheap.offer(nums[i]);
            if (minheap.size() > k) {
                System.out.println(minheap.poll());
            }
            while (!minheap.isEmpty()) {
                System.out.println(minheap.poll());
            }
        }

    }

    public List<Integer> KClosestNumbers(int[] nums, int k, int x) {
        List<Integer> list = new ArrayList<>();
        PriorityQueue<Pair> maxheap = new PriorityQueue<>((a, b) -> {
            if (a.diff == b.diff) {
                return b.num - a.num;
            }
            return a.diff - b.diff;
        });
        for (int i = 0; i < nums.length; i++) {
            Integer diff = Math.abs(nums[i] - x);
            Integer num = nums[i];
            maxheap.offer(new Pair(diff, num));
            if (maxheap.size() > k) {
                maxheap.poll();
            }
        }
        while (!maxheap.isEmpty()) {
            list.add(maxheap.poll().num);
            maxheap.poll();
        }

        return list;
    }

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> minheap = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Map.Entry<Integer, Integer> hashmap : map.entrySet()) {
            minheap.offer(hashmap);
            if (minheap.size() > k) {
                minheap.poll();
            }
        }
        int[] ans = new int[k];
        int index = 0;
        while (!minheap.isEmpty()) {
            ans[index] = minheap.poll().getKey();
            index++;
        }
        return ans;
    }

    public int[] FrequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> minheap = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Map.Entry<Integer, Integer> hashmap : map.entrySet()) {
            minheap.offer(hashmap);

        }
        int[] ans = new int[nums.length];
        int index = 0;
        while (!minheap.isEmpty()) {
            ans[index] = minheap.poll().getKey();
            index++;
        }
        return ans;
    }

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxheap = new PriorityQueue<>((a, b) -> Integer.compare(distance(b), distance(a)));
        for (int[] point : points) {
            maxheap.offer(point);
            if (maxheap.size() > k) {
                maxheap.poll();
            }
        }
        int ans[][] = new int[k][2];
        for (int i = 0; i < k; i++) {
            ans[i] = maxheap.poll();
        }
        return ans;

    }

    public int distance(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }

    public int MinCostToConnectRope(int[] arr) {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for (int num : arr) {
            minheap.offer(num);
        }
        int totalcost = 0;
        while (minheap.size() >= 2) {
            int rope1 = minheap.poll();
            int rope2 = minheap.poll();
            totalcost = totalcost + rope1 + rope2;
            minheap.offer(rope1 + rope2);
        }
        return totalcost;

    }

    public int SumVariation(int[] arr, int k1, int k2) { // find the sum of elements between k1th smallest and k2th smallest element
           int a=findKthSmallest(arr, k1);
           int b=findKthSmallest(arr, k2);
           int sum=0;

           for(int i=0;i<arr.length;i++){
            if(arr[i]>a && arr[i]<b){
                sum=sum+arr[i];
            }


           }
           return sum;
                                                         

    }

    public static void main(String[] args) {
        Heaps obj = new Heaps();
        int[] arr = { 1, 2, 3, 4, 5 };
        int[] nums={20, 8, 22, 4, 12, 10, 14};
        // int ans = obj.MinCostToConnectRope(arr);
        System.out.println(obj.SumVariation(nums, 3, 6));

    }
}