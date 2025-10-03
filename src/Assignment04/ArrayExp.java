package Assignment04;

public class ArrayExp {



    public static void ReverseArray(String[] arr) {
            System.out.println("This is the reverse array");
            for (int i = arr.length - 1; i >= 0; i--) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }

    public static void NormalizeArray(String[] arr) {
            System.out.println("This is the normalize array");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
    }
    public static void main(String[] args){

            String[] arr = {"Ywet","Nu","Wai"};

            ReverseArray(arr);
            NormalizeArray(arr);


        }
    }


