// this is the ptimal sol square root of n will give the no. of count of all perfect square till n;
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}


// the brute foce appraoch will be we will statrt loop form  to n and will check if i is perfect square  then count++ 

// class Solution {
//     public int bulbSwitch(int n) {
//         int count = 0;

//     for(int i =1;i<=n;i++){
//         int root =(int) Math.sqrt(i);
//         if(root*root == i ){
//             count++;
//         }
//     }
//     return count;

//     }
// }

