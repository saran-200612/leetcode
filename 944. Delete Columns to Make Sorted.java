class Solution {
    public int minDeletionSize(String[] strs) {
        int n=strs.length,m=strs[0].length(),cnt=0;
        char []f=strs[0].toCharArray();
        for(int i=1;i<n;i++){
            for(int j=0;j<m;j++){
                if(strs[i].charAt(j)<strs[i-1].charAt(j)&&f[j]!='.'){
                    f[j]='.';
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
