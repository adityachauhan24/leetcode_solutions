

class Solution {
    public int distributeCandies(int[] candy) {
        HashSet<Integer>set=new HashSet<>();
        for(int x:candy)
          set.add(x);

        if(candy.length/2 >= set.size())
          return set.size();

          return candy.length/2;  
    }
}