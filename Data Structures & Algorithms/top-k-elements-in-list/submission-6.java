class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums) {
            map.merge(num,1,Integer::sum);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.getValue(), b.getValue()));

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            pq.offer(entry);
            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[] result = new int[k];

        for(int i = 0; i < k;i++){
            Map.Entry<Integer, Integer> entry = pq.poll();
            result[i] = entry.getKey();

        }


        return result;
    }
}
