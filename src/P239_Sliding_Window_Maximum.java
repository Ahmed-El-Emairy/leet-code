import java.util.ArrayDeque;
import java.util.Deque;

public class P239_Sliding_Window_Maximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] maximums = new int[nums.length - k + 1];
        Deque<Integer> window = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
            if (!window.isEmpty() && window.peekFirst() <= i - k)
                window.pollFirst();

            while (!window.isEmpty() && nums[window.peekLast()] <= nums[i])
                window.pollLast();

            window.offerLast(i);

            if (i >= k - 1)
                maximums[i - k + 1] = nums[window.peekFirst()];
        }
        return maximums;
    }
}
