class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int Max=candies[0];
        for(int i=1; i<candies.length; i++){
            int curr_max= candies[i];
            if(Max<curr_max){
                Max= curr_max;
            }
        }
        List<Boolean> result = new ArrayList<>();
        for(int j=0; j<candies.length; j++){
           int more_candy = candies[j]+extraCandies;
           if(more_candy>=Max){
            result.add(true);
           }
           else{
            result.add(false);
           }
        }
        return result;
    }
}