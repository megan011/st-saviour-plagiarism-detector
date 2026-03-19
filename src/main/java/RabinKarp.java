public class RabinKarp {
   public final static int d = 256;

   public static boolean search(String pattern, String txt, int q) {
       int m = pattern.length();
       int n = txt.length();
       int p = 0; // hash for pattern
       int t = 0; // hash for text
       int h = 1;

       for (int i = 0; i < m - 1; i++)
           h = (h * d) % q;

       // Calculate hash values
       for (int i = 0; i < m; i++) {
           p = (d * p + pattern.charAt(i)) % q;
           t = (d * t + txt.charAt(i)) % q;
       }

       // Slide pattern over text
       for (int i = 0; i <= n - m; i++) {

           // If hash matches, check characters
           if (p == t) {
               int j;
               for (j = 0; j < m; j++) {
                   if (txt.charAt(i + j) != pattern.charAt(j))
                       break;
               }

               if (j == m)
                   return true;
           }

           // Calculate next hash
           if (i < n - m) {
               t = (d * (t - txt.charAt(i) * h) + txt.charAt(i + m)) % q;

               if (t < 0)
                   t += q;
           }
       }

       return false;
   }
}
