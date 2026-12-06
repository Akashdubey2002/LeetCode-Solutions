// Last updated: 12/6/2026, 12:11:50 PM
1class Solution {
2    public String resultingString(String s) {
3        Stack<Character> st = new Stack< Character>();
4        StringBuilder sb = new StringBuilder();
5        for(int i =0; i< s.length();i++){
6            Character c = s.charAt(i);
7            if(st.size() == 0 || ((Math.abs(c - st.peek()) != 1 ) && (Math.abs(c - st.peek()) != 25 ))) {
8                st.push(c);}
9            else 
10            st.pop();
11            }
12            for(Character c: st){
13                sb.append(c);
14                // st.pop();
15            }
16            return sb.toString();
17        }
18    
19}