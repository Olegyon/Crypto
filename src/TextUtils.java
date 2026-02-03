public class TextUtils {

    public static int indexOf(char c) {
        char lower = Character.toLowerCase(c);
        for (int i = 0; i < Constants.ALPHABET.length; i++) {
            if (Constants.ALPHABET[i] == lower) {
                return i;
            }
        }
        return -1;
    }

    public static int normalizeKey(int key) {
        int len = Constants.ALPHABET.length;
        key = key % len;
        if (key < 0) key += len;
        return key;
    }

    public static char shiftChar(char c, int shift) {
        int len = Constants.ALPHABET.length;

        boolean upper = Character.isUpperCase(c);
        int index = indexOf(c);

        if (index == -1) return c;

        int newIndex = (index + shift) % len;
        if (newIndex < 0) newIndex += len;

        char res = Constants.ALPHABET[newIndex];
        if (upper) res = Character.toUpperCase(res);
        return res;
    }
}