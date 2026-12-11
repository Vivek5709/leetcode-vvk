class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int n = s.length();
    int m = t.length();

    if (n > m) return false;

    int[] left = new int[n];
    int[] right = new int[n];

    Arrays.fill(left, -1);
    Arrays.fill(right, -1);

    int ptr1 = 0;
    int ptr2 = 0;

    while (ptr1 < n && ptr2 < m) {

        if (s.charAt(ptr1) == t.charAt(ptr2)) {
            left[ptr1] = ptr2;
            ptr1++;
        }

        ptr2++;
    }

    if (ptr1 == n) return true;

    ptr1 = n - 1;
    ptr2 = m - 1;

    while (ptr1 >= 0 && ptr2 >= 0) {

        if (s.charAt(ptr1) == t.charAt(ptr2)) {
            right[ptr1] = ptr2;
            ptr1--;
        }

        ptr2--;
    }

    for (int i = 0; i < n; i++) {

        int prefix = (i == 0) ? -1 : left[i - 1];
        int suffix = (i == n - 1) ? m : right[i + 1];

        if ((i == 0 || prefix != -1) &&
            (i == n - 1 || suffix != -1) &&
            prefix + 1 < suffix) {

            return true;
        }
    }

    return false; 
    }
}