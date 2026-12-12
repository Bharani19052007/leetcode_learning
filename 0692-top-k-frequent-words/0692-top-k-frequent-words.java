class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:words){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        PriorityQueue<String> pq=new PriorityQueue<>((a,b)->{
            int high=map.get(a)-map.get(b);
            if(high!=0){
                return high;
            }
            return b.compareTo(a);
        });
        for(String word:map.keySet()){
            pq.offer(word);
            if(pq.size()>k){
                pq.poll();
            }
        }
        LinkedList<String> res=new LinkedList<>();
        while(!pq.isEmpty()){
            res.addFirst(pq.poll());
        }
        return res;
    }
}