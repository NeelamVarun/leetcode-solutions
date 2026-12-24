
import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {

        // 1. Create a Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        // 2. Insert all stones into the heap
        for (int stone : stones) {
            pq.add(stone);
        }

        // 3. Smash stones while at least two remain
        while (pq.size() >= 2) {

            int first = pq.poll();
            int second = pq.poll();

            // 4. Insert the difference if weights are unequal
            if (first != second) {
                pq.add(first - second);
            }
        }

        // 5. Return the remaining stone's weight
        return pq.isEmpty() ? 0 : pq.peek();
    }
}
