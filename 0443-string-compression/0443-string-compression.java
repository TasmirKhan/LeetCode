class Solution {
    public int compress(char[] chars) {
        int i = 0, j = 0; int idx = 0;
        int n = chars.length;
        StringBuilder sb = new StringBuilder();
        while( j < n ){
            while(j < n && chars[i] == chars[j]){ j++;}
            chars[idx++] = chars[i];
            if(j-i > 1){
                String x = Integer.toString(j-i);
                for(int k = 0 ; k < x.length() ; k++){
                    chars[idx++] = x.charAt(k);
                }
                // if(j-i < 10){ chars[idx++] = x; }
                // else if(j-i < 100){ chars[idx++] = x/10; chars[idx++] = x%10; }
                // else if(j-i < 1000){chars[idx++] = x/100; chars[idx++] = ((x/10)%10); chars[idx++] = x%10;  }
                // else if(j-i < 10000){chars[idx++] = x/1000; chars[idx++] =((x/100)%10);  chars[idx++] = ((x/10)%10); chars[idx++] = x%10;  } 
            }

            i = j;
            // sb.append(chars[i]);
            // if(j-i > 1) sb.append(j-i); 
            
        }
        return idx;
    }
}