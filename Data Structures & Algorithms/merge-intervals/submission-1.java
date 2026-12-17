class Solution {
    public int[][] merge(int[][] intervals) {
        
        //sort on the basis of start
        Arrays.sort(intervals, (a, b)-> Integer.compare(a[0], b[0])); 

        List<int[]> result = new ArrayList<>(); 


        int[] current = intervals[0]; 

        for(int i = 1; i < intervals.length; i++){

            int[] nextInterval = intervals[i]; 

           //check if current and next overlaps

           if(current[1] >= nextInterval[0]){
                current[1] = Math.max(current[1], nextInterval[1]); 
           } else{//if they dont overlaps

            result.add(current);
            current = nextInterval;  

           }
        }
        //add the last remaining intervals
        result.add(current); 
        

        return result.toArray( new int[result.size()][]); 
    }
}
