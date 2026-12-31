class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0;

        for(int pile : piles) {
            maxPile = Math.max(pile,maxPile);
        }

        int start = 1;
        int end = maxPile;
        int minSeen = Integer.MAX_VALUE;

        while(start <= end) {
            int midx = Math.floorDiv(start + end, 2);
            long hoursNeeded = 0;

            for(int num : piles) {
                hoursNeeded += Math.ceilDiv(num,midx);
            }

            if(hoursNeeded > h) {
                start = midx + 1;
            } else {
                minSeen = Math.min(minSeen, midx);
                end = midx - 1;
            }
        }

        return minSeen;
    }
}