class Solution {
    public int[] countBits(int n) {
        int a[]=new int[n+1];
        for(int i=0;i<=n;i++){
            int c=0;
            int x=i;
            while(x!=0){
            if((x&1)!=0) {
                c++;

             }x>>=1;
         }a[i]=c;
        }return a;
    }
}
