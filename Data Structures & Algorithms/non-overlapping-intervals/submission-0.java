class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a ,b ) -> Integer.compare(a[1], b[1]));

        int prevEnd = intervals[0][1]; 
        int count = 0; 

        for(int i = 1; i < intervals.length; i++){

            //overlapping conditon
            if(intervals[i][0] < prevEnd){
                count++; //remove it
            } else{

                prevEnd = intervals[i][1]; 

            }
        }

        return count; 
        
    }
}
