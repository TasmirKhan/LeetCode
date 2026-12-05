class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack();
        for(char c : s.toCharArray()){
            if(st.isEmpty()){ st.push(c); }
            else{
                char a = st.peek();
                if( Math.abs(c - a) == 1 || Math.abs(c-a) == 25){st.pop();}
                else{st.push(c);}
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        
        return sb.reverse().toString();

        // Two pointer (Failed Approach)
        // int n = s.length();
        // int i = 0;
        // int j = n - 1;
        // while(i < j){
        //      if((i<n && i+1<n) && Math.abs(s.charAt(i) - s.charAt(i+1)) == 1 || Math.abs(s.charAt(i) - s.charAt(i+1)) == 25   ){
        //         i+=2;
        //     }

        //     else if((i<n && j<n) && Math.abs(s.charAt(i) - s.charAt(j)) == 1 || Math.abs(s.charAt(i) - s.charAt(j)) == 25){
        //         i++; j--;
        //     }
           
        //     else{break;}
        // }

        // StringBuilder sb = new StringBuilder();
        // for(int x = i ; x <= j ; x++){
        //     sb.append(s.charAt(x));
        // }
        // return sb.toString();
    }
}