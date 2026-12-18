class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;

        // sort intervals based on starting poing
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] sortedQueries = new int[m][2];

        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        // sort queries in ascending order
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        // minHeap based on interval length
        // storing length and endPoint
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] result =
            new int[m]; // to store result of min length of the interval where query exists

        int i = 0;

        for (int j = 0; j < m; j++) {
            int query = sortedQueries[j][0];
            int originalIndex = sortedQueries[j][1];

            while (i < n && intervals[i][0] <= query) {
                int start = intervals[i][0];
                int end = intervals[i][1];

                // calcualte length
                int length = end - start + 1;
                pq.offer(new int[] {length, end});
                i++;
            }

            while (
                !pq.isEmpty() && pq.peek()[1] < query) { // removingIntervalsThatDoesntContainQuery
                pq.poll();
            }

            if (!pq.isEmpty()) { // shortest lenght interval would be at the top. 
                result[originalIndex] = pq.peek()[0];
            } else
                result[originalIndex] = -1; 
        }

        return result; 
    }
}
