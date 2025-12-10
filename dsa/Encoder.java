public class Encoder {
    public static String encodeUppercaseGroups(String S) {
        if (S == null || S.length() == 0) return "0";

        StringBuilder sb = new StringBuilder();
        int groups = 0;
        int i = 0, n = S.length();

        while (i < n) {
            char ch = S.charAt(i);
            int j = i + 1;
            while (j < n && S.charAt(j) == ch) j++;
            int len = j - i;
            groups++;

            int position = ch - 'A' + 1;
            sb.append(ch).append(position);
            if (len > 1) sb.append('*');

            i = j;
        }

        sb.append(groups);
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(encodeUppercaseGroups("A"));      // A11
        System.out.println(encodeUppercaseGroups("AB"));     // A1B22
        System.out.println(encodeUppercaseGroups("AABBC"));  // A1*B2*C33
        System.out.println(encodeUppercaseGroups(""));       // 0
    }
}
