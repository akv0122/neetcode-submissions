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
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        for (int i = 1; i < intervals.size(); i++) {
            int prevEnd = intervals.get(i - 1).end; // prev meeting ending time

            int currStart = intervals.get(i).start; // curr meeting starting time

            if (prevEnd > currStart) {
                return false;
            }


        }

        return true; 
    }
}
