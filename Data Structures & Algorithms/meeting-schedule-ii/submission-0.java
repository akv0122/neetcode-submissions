/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals == null || intervals.isEmpty())
            return 0;

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(intervals.get(0).end); // first meeting end time added in Queue

        for (int i = 1; i < intervals.size(); i++) {
            Interval currMeeting = intervals.get(i);

            int lastEnd = pq.peek();

            if (lastEnd <= currMeeting.start) {
                pq.poll(); // room is available reuse it.
            }

            pq.offer(currMeeting.end);
        }

        return pq.size(); 
    }
}
