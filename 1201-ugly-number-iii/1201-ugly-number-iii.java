class Solution {
    private long gcd(long a , long b){
        if(a == 0) return b;
        if(b == 0) return a;
        return gcd(b%a, a);
    }

    private long lcm(long a, long b, long limit){
        
        if(a>limit || b > limit){ return limit + 1; }
        long gcd = gcd(a,b);
        long reduced = a/gcd;
        if(reduced > limit/b){
            return limit + 1;
        }

        return reduced*b;

    }

    public long countUgly(long x, long a, long b, long c){
        long ab = lcm(a,b,x);
        long bc = lcm(b,c,x);
        long ac = lcm(a,c,x);
        long abc = lcm(ab, c, x);

        return x/a + x/b + x/c - x/ab - x/bc - x/ac + x/abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

    // Optimal approach 
    long low = 1;
    long high = 2_000_000_000L;

    while(low < high){
        long mid = low + (high-low)/2;
        long count = countUgly(mid,a,b,c);

        if(count >= n){
            high = mid;
        }
        else{
            low = mid+1;
        }
    }
    return (int) low;


    // Better Using Multiples of given number O(n);
    //     long nexta = a;
    //     long nextb = b;
    //     long nextc = c;
    //     int count = 0;
    //     long num = 0;

    //    for(int i = 1 ; i<= n ; i++){
    //         num = Math.min(nexta, Math.min(nextb, nextc));
    //         if(num%a == 0)nexta += a;
    //         if(num%b == 0)nextb += b;
    //         if(num%c == 0)nextc += c;
    //    }

    //    return (int)num;



        // Brute Force (O(x))
        // int count = 0;
        // int num = 1;
        // while(true){
        //     if(num%a == 0 || num%b == 0 || num%c == 0){
        //         count++;
        //     }
        //     if(count == n) return num;
        //     num++;
        // }
        // // return num;
    }
}