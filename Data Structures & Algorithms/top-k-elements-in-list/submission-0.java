class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int a[]=new int[k];
        Map<Integer,Integer> map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        // int max=0;
        for(int i=0;i<k;i++){
            int max=Integer.MIN_VALUE;
            int b=0;
            for(int x:map.keySet()){
                if(map.get(x)>max) {max=map.get(x);b=x;}
            }
                a[i]=b;
                map.remove(b);
            
        }
        return a;
    }
}
