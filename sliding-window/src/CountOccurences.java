import java.util.Arrays;

public class CountOccurences {
    /*O(NxKLog(K))*/
    public int unOptimizedSearch(String pat, String txt) {
        int right = 0, left = 0;
        int count = 0;
        int k = pat.length();
        StringBuilder st = new StringBuilder();

        if(k > txt.length()) return 0;

        char[] patArr = pat.toCharArray();
        Arrays.sort(patArr);

        String patRefined = new String(patArr);

        while(right < txt.length()){
            int winSize = right - left + 1;

            st.append(txt.charAt(right));

            if(winSize == k){
                char[] winArr = st.toString().toCharArray();
                Arrays.sort(winArr);
                String winRefined = new String(winArr);

                if(patRefined.contains(winRefined)){
                    count++;
                }

                st.deleteCharAt(0);
                left++;
            }

            right++;
        }

        return count;
    }


    /*O(26)*/
    public int searchOptimized(String pat, String txt) {
        int right = 0, left = 0;
        int count = 0;
        int k = pat.length();
        int n = txt.length();

        int[] patFreq = new int[26];
        int[] winFreq = new int[26];

        if (k > n) return 0;

        for(char ch : pat.toCharArray()){
            patFreq[ch - 'a']++;
        }

        while(right < n){
            int windowSize = right - left + 1;

            winFreq[txt.charAt(right) - 'a']++;

            if(windowSize == k){

                if(isSame(patFreq, winFreq)){
                    count++;
                }

                winFreq[txt.charAt(left) - 'a']--;
                left++;
            }

            right++;
        }

        return count;
    }


    private boolean isSame(int[] a, int[] b){
        for(int i=0; i<26; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }
}
