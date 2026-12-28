class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if(n == 0) return 1;
        if(N < 0) {N = -1*N; return 1.0/Math.pow(x,N); }
        return Math.pow(x,N);
    }
}