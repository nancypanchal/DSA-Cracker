class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
      int[] nums=new int[m+n];
      int i =0;
      int j =0;
      int k =0;
      while(i<m&&j<n){
        
        if(nums1[i]>nums2[j]){
            nums[k]=nums2[j];
            j++;
            k++;
        }
        else if(nums1[i]<nums2[j]){
            nums[k]=nums1[i];
            i++;
            k++;
        }
        
        else {
            nums[k]=nums1[i];
            k++;
            nums[k]=nums2[j];
            i++;
            j++;
            k++;
        }
        
       
      } 
      while(i<m){
        nums[k]=nums1[i];
        k++;
        i++;
      }
       while(j<n){
        nums[k]=nums2[j];
        k++;
        j++;
      }
       
       for(int x=0;x<m+n;x++){
        nums1[x]=nums[x];
       }
    }
}