package DSA_Problem_Code.Two_POinters_Problem;



public class CountUniqueEle {

    public static int uniqueElement(int []aar){
       if (aar.length==0){
           return 0;
       }
       int count =1;
       for (int i =0;i< aar.length-1;i++){
           if (aar[i]!=aar[i+1]){
               count++;
           }
       }
       return count;
    }

    static void main(String[] args) {
        int []arr = {1,1,2,2,3,3,4,4,5};
        int size = uniqueElement(arr);
        System.out.println(size);

        for (int k =0;k<size;k++){
            System.out.println(arr[k]);
        }

    }
}
