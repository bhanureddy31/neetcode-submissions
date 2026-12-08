class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String,List<String>> mp=new HashMap<>();
       List<List<String>> ans=new ArrayList<>();
       for(String st:strs){
        String x=st;
        char c[]=x.toCharArray();
        Arrays.sort(c);
        String sb=new String(c);
        if(!mp.containsKey(sb)) mp.put(sb,new ArrayList<>());
        mp.get(sb).add(x);
       }
       for(String ss:mp.keySet()){
        List<String> in=new ArrayList<>();
        int y=mp.get(ss).size();
        for(int i=0;i<y;i++) in.add(mp.get(ss).get(i));
        ans.add(in);
       }return ans; 
    }
}
