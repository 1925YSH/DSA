class Solution {
    public int secondHighest(String s) {
        
        int n = s.length()-1;

          ArrayList<Integer> list= new ArrayList<>();

        for(char ch : s.toCharArray()){
            
            if(Character.isDigit(ch)){

     if(!list.contains(ch -'0')){
        
        list.add(ch - '0');
        
        }
                
            }

        }

        Collections.sort(list);

        if (list.size() < 2) {
            return -1;
        } else {
            return list.get(list.size() - 2);
        }





      //  Character.isDigit()
    }
}