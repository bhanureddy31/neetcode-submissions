class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int r[]=new int[temperatures.length];
        Arrays.fill(r,0);
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<temperatures.length;i++){
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
                int idx=st.pop();
                r[idx]=i-idx;
            }
            st.push(i);
        }
        return r;
    }
}
