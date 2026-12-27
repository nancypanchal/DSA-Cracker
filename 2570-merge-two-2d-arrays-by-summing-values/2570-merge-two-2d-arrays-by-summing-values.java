class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
    int[][]nums=new int[nums1.length+nums2.length][2];
     int i =0;
     int j =0;
     int k =0;
     while(i<nums1.length&&j<nums2.length){
     if(nums1[i][0]==nums2[j][0]){
        nums[k][0]=nums1[i][0];
        nums[k][1]=nums1[i][1]+nums2[j][1];
        i++;
        j++;
        k++;
     }   
     else if(nums1[i][0]!=nums2[j][0]&&nums1[i][0]<nums2[j][0]){
        nums[k]=nums1[i];
        i++;
        k++;
     }
     
     else{
        nums[k]=nums2[j];
        j++;
       
        k++;
     }
     }
     while(i < nums1.length) {
            nums[k++] = nums1[i++];
        }

        while(j < nums2.length) {
            nums[k++] = nums2[j++];
        }

        return Arrays.copyOf(nums, k);
     
    }
}