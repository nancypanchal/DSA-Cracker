class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
       int []array= new int[102];
       for(List<Integer>car:nums){
       int start=car.get(0);
       int end = car.get(1);
       array[start]++;
       array[end+1]--;}
       int coveredPoints=0;
       int activeCars=0; 
       for(int i =1;i<=100;i++){
        activeCars +=array[i];
        if(activeCars>0){
            coveredPoints++;
        }

       }
       return coveredPoints;
    }
}