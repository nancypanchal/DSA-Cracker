class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n=s.length();
        int[] arr=new int[n+1];
        for(int[] shift:shifts){
            int start=shift[0];
            int end=shift[1];
            int dir=shift[2];
            int val=dir==1?1:-1;
            arr[start]+=val;
            arr[end+1]-=val;
        }
        StringBuilder sb=new StringBuilder();
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            int shift=((s.charAt(i)-'a'+sum)%26+26)%26;
            sb.append((char)('a'+shift));
        }
        return sb.toString();
    }
}