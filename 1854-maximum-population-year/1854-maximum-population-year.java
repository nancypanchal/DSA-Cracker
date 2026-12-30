class Solution {
    public int maximumPopulation(int[][] logs) {
       int array[]=new int [101];
       for(int[]log:logs){
        array[log[0] - 1950]++;
        array[log[1] - 1950]--;

       }
       int maxPopulation =0;
       int currentPopulation=0;
       int earPopulationYear= 1950;
       for(int i =0;i<101;i++){
        currentPopulation += array[i];
        if(currentPopulation>maxPopulation){
            maxPopulation = currentPopulation;
            earPopulationYear =1950+i;
        }
       } 
        return earPopulationYear;
    }
}