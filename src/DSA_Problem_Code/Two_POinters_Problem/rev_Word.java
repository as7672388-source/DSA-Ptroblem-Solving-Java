package DSA_Problem_Code.Two_POinters_Problem;

public class rev_Word {
    public static void rev(String str){

        char arr[] = str.toCharArray();
        int left = 0;
        int right = arr.length-1;


        while (left<right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        for (char ch : arr)
            System.out.print(ch);

    }

    static void main(String[] args) {
        String st = "abhay singh thakur";
        rev(st);
    }

}
