class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length(),n=t.length();
        int [] left=new int[m];
        int p=0;
        for(int i=0;i<m;i++){
            while(p<n&&t.charAt(p)!=s.charAt(i)){
                p++;
            }
            if(p==n){
                while(i<m) left[i++]=-1;
                break;
            }
            left[i]=p;
            p++;
        }
        if(left[m-1]!=-1) return true;
        int[]right=new int[m];
        p=n-1;
        for(int i=m-1;i>=0;i--){
            while(p>=0&& t.charAt(p)!=s.charAt(i)){
                p--;
            }
            if(p<0){
                while(i>=0) right[i--]=-1;
                break;
            }
            right[i]=p;
            p--;
        }
        for(int i=0;i<m;i++){
            int pre=(i==0) ? -1:left[i-1];
            int suf=(i==m-1) ? n:right[i+1];
            if((i==0||pre!=-1)&&(i==m-1||suf!=-1)&&pre<suf-1) return true;
        }
        return false;
    }
}