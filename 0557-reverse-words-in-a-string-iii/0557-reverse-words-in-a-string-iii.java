class Solution {
    public String reverseWords(String s) {
        char[] arr = s.toCharArray();
        int start = 0;
        int i = 0;

        while (i <= arr.length) {
            if (i == arr.length || arr[i] == ' ') {
                int left = start;
                int right = i - 1;
                char temp;

                while (left < right) {
                    temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    left = left + 1;
                    right = right - 1;
                }

                start = i + 1;
            }
            i = i + 1;
        }

        return new String(arr);
    }
}
