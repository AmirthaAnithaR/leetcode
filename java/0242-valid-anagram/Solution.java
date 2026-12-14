class Solution {
    public boolean isAnagram(String s, String t) {
        int s1 = s.length();
        int s2 = t.length();

        if (s1 == s2) {
            char[] a1 = s.toCharArray();
            char[] a2 = t.toCharArray();

            Arrays.sort(a1);
            Arrays.sort(a2);

            String f1 = new String(a1);
            String f2 = new String(a2);

            if (f1.equals(f2)) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }

    }
}