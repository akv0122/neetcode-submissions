class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (groupSize <= 0 || hand.length % groupSize != 0)
            return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int val : hand) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        while (!map.isEmpty()) {
            int firstCard = map.firstKey();

            for (int i = 0; i < groupSize; i++) {
                int currCard = firstCard + i;

                if (!map.containsKey(currCard))
                    return false;

                int count = map.get(currCard);

                if (count == 1) {
                    map.remove(currCard);
                } else {
                    map.put(currCard, count - 1);
                }
            }
        }

        return true; 
    }
}
