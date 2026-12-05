class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] st = new char[n+1];
        int top = -1;

        for(int i = 0 ; i < n ; i++){
            char curr = s.charAt(i);

            if(top == -1){ st[++top] = curr; }
            else{
                char tchar = st[top];
                int diff = Math.abs(curr - tchar);
                if((curr == 'a' && tchar == 'z') || (curr == 'z' && tchar == 'a')){
                    top--;
                }
                else if(diff == 1){ top--; }
                else{st[++top] = curr; }
            }
        }

        return new String(st , 0 , top+1);

        // Using Built in Stack O(n) { optimal }
        // Stack<Character> st = new Stack();
        // for(char c : s.toCharArray()){
        //     if(st.isEmpty()){ st.push(c); }
        //     else{
        //         char a = st.peek();
        //         if( Math.abs(c - a) == 1 || Math.abs(c-a) == 25){st.pop();}
        //         else{st.push(c);}
        //     }
        // }
        // StringBuilder sb = new StringBuilder();
        // while(!st.isEmpty()){
        //     sb.append(st.pop());
        // }
        
        // return sb.reverse().toString();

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