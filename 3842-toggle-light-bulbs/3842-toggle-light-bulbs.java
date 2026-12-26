class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();

        TreeSet<Integer> set = new TreeSet<>();

        for(int i =0;i<n;i++){

            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
            }
           else if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }
        }


        return new ArrayList<>(set);
    }
}