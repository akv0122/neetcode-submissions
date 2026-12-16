class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastIndex = new int[26];

        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();

        int start = 0;
        int end = 0;

        // traverse the String
        for (int i = 0; i < s.length(); i++) {
            int last = lastIndex[s.charAt(i) - 'a'];

            end = Math.max(last, end);

            if (i == end) {
                result.add(end - start + 1); // length of the partition
                start = i + 1;
            }
        }


        return result; 
    }
}
