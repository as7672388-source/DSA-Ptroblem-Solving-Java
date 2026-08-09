package DSA_Problem_Code;

public class findLArgeElement {

    public static int firstLargeElem(int []arr)
    {
        int max = arr[0];

        for(int i = 0; i<arr.length; i++){
            if (arr[i] >max){
                max = arr[i];

            }

        }
        return max;

    }

    static void main(String[] args) {
        int []arr = {23,45,64,6,77,86,3};

        System.out.println("kfhjk" + firstLargeElem(arr));


        }
    }

