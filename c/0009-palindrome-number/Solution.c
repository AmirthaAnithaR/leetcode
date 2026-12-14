bool isPalindrome(int x) {
    if (x < 0) {
        return false; 
    }
    int t = x;
    long int r = 0;
    while (x != 0) {
        long int rem = x % 10;
        r = r * 10 + rem;
        x = x / 10;
    }

    return (t == r);
}
