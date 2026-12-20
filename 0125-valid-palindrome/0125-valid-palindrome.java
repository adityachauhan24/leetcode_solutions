
class Solution {

    public boolean isalphanumeric(char ch) {
        if ((ch >= '0' && ch <= '9') ||
            (Character.toLowerCase(ch) >= 'a' &&
             Character.toLowerCase(ch) <= 'z')) {
            return true;
        }

        return false;
    }

    public boolean isPalindrome(String s) {

        int st = 0, e = s.length() - 1;

        while (st < e) {

            if (!isalphanumeric(s.charAt(st))) {
                st++;
                continue;
            }

            if (!isalphanumeric(s.charAt(e))) {
                e--;
                continue;
            }

            if (Character.toLowerCase(s.charAt(st)) !=
                Character.toLowerCase(s.charAt(e))) {
                return false;
            }

            st++;
            e--;
        }

        return true;
    }
}
