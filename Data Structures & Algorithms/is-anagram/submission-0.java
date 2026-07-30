class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charsOfStringS = s.toCharArray();
        char[] charsOfStringT = t.toCharArray();
        Arrays.sort(charsOfStringS);
        Arrays.sort(charsOfStringT);
        String sortedS = new String(charsOfStringS);
        String sortedT = new String(charsOfStringT);
        System.out.println(sortedS);
        System.out.println(sortedT);

        if (sortedS.equals(sortedT)) {
            return true;
        }
        return false;
    }
}
