package DSA_Problem_Code.Ex1_Mix_Problem_Solving_Package;

public class isHavingRange {
    public static int linearSearch(int []arr,int k){
        int index = -1;
        for (int i =0;i<arr.length;i++){
            if (arr[i]==k){
                index=i;
                break;
            }
        }
        return index;
    }
    static boolean checkElement(int[]Arr, int start , int end){
//        start = 2;
//        end = 5;
        for (int i = start;i<=end;i++){
            if (linearSearch(Arr, i )== -1){
                return false;
            }
        }
        return true;
    }
    static void main(String[] args) {
        isHavingRange range = new isHavingRange();
        int []res ={123,234,435,32,44,53,4,3};

        boolean result = range.checkElement(res,234,3);
        System.out.println(result);
    }
}
