package DSA_Problem_Code.Ex1_Mix_Problem_Solving_Package;

import java.util.Arrays;

public class mergeArray {
    //Agar interviewer pooche:
    //"How many approaches do you know?"
    //Aap bol sakte hain:
    //Brute Force (Extra Array)
    //Swap + Sort
    //Insertion Method
    //Gap Method (Optimal)


    /// Approach 3: Insertion Method (Without Sorting)
    /// Ye interview me kaafi poocha jata hai./// Logic/// a[i] aur b[0] compare karo.
    /// Agar a[i] > b[0]/// Swap karo./// b[0] ko uski correct position par insert kar do.


        static void merge(int[] a, int[] b) {

            int n = a.length;
            int m = b.length;

            for (int i = 0; i < n; i++) {

                if (a[i] > b[0]) {

                    int temp = a[i];
                    a[i] = b[0];
                    b[0] = temp;

                    // Place first element of b at correct position
                    int first = b[0];
                    int k;

                    for (k = 1; k < m && b[k] < first; k++) {
                        b[k - 1] = b[k];
                    }

                    b[k - 1] = first;
                }
            }
        }

        public static void main(String[] args) {

            int[] a = {2,4,7,10};
            int[] b = {2,3};

            merge(a,b);

            System.out.println(Arrays.toString(a));
            System.out.println(Arrays.toString(b));
        }
    }

//    Better Approach (Swap + Sort)
//Logic
//a ka last element aur b ka first element compare karo.
//Agar a[last] > b[first]
//Swap kar do.
//End me dono arrays ko alag-alag sort kar do.


///      import java.util.Arrays;
///
/// public class MergeArrays {
///
///     public static void merge(int[] a, int[] b) {
///
///         int n = a.length;
///         int m = b.length;
///
///         int left = n - 1;
///         int right = 0;
///
///         while (left >= 0 && right < m) {
///
///             if (a[left] > b[right]) {
///
///                 int temp = a[left];
///                 a[left] = b[right];
///                 b[right] = temp;
///
///                 left--;
///                 right++;
///
///             } else {
///                 break;
///             }
///         }
///
///         Arrays.sort(a);
///         Arrays.sort(b);
///     }
///
///     public static void main(String[] args) {
///
///         int[] a = {2,4,7,10};
///         int[] b = {2,3};
///
///         merge(a,b);
///
///         System.out.println(Arrays.toString(a));
///         System.out.println(Arrays.toString(b));
///
///     }
/// }