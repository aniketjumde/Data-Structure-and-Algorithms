class Solution {
    public int minCost(int[] arr) {
        // code here
        Queue<Integer> qu=new PriorityQueue<>();
        
        for(int num:arr)
        {
            qu.add(num);
        }
        
        int totalCost=0;
        int cost=0;
        while(qu.size()>1)
        {
            cost=qu.poll()+qu.poll();
            totalCost+=cost;
            qu.add(cost);
        }
        
        return totalCost;
    }
}