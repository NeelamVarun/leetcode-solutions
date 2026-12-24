import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {

        // Part 1: Create Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int scores : score) {
            pq.add(scores);
        }

        // Part 2: Store score and original index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < score.length; i++) {
            map.put(score[i], i);
        }

        // Part 3: Create result array
        String[] result = new String[score.length];

        int rank = 1;

        // Part 4: Assign ranks
        while (!pq.isEmpty()) {

            int currentScore = pq.poll();

            int originalScore = map.get(currentScore);

            if (rank == 1) {
                result[originalScore] = "Gold Medal";
            }
            else if (rank == 2) {
                result[originalScore] = "Silver Medal";
            }
            else if (rank == 3) {
                result[originalScore] = "Bronze Medal";
            }
            else {
                result[originalScore] = String.valueOf(rank);
            }

            rank++;
        }

        return result;
    }
}