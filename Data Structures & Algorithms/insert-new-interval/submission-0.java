class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length; 

        int i = 0; 

        List<int[]> result = new ArrayList<>(); 

        

        while( i < n &&  (intervals[i][1] < newInterval[0])){
                result.add(intervals[i]); 
                i++; 

            }

            //currInterval end value < new Interval start means its not overlapping
            

            //overlapping condition : interval starting <= new interval end
        while(i < n && intervals[i][0] <= newInterval[1]){

                //start expand
                newInterval[0] = Math.min(intervals[i][0], newInterval[0]); 

                //end expand
                newInterval[1] = Math.max(intervals[i][1], newInterval[1]); 

                i++;



            }

            result.add(newInterval); 

        
        //adding remaining ones
        while(i < n){
            result.add(intervals[i]); 
            i++;
        }



        int[][] resultArray = new int[result.size()][];

        return result.toArray(resultArray); 
        
    }
}
