package h2;

public class H2_main {

    public static void main(String[] args) {

        int n = 299;                
        int digits = 0;             
        int[] a = new int[9];       
        
        if (n == 0) {
            digits = 1;
        } else {
            int x = n;
            while (x > 0) {
                digits++;
                x /= 10;
            }
        }

        int index = 8;     

        int x = n;
        while (x > 0) {
            a[index] = x % 10;   
            x /= 10;             
            index--;            
        }

        System.out.print("Array: [ ");
        for (int y : a) {
            System.out.print(y + " ");
        }
        System.out.println("]");
        System.out.println("digits: " + digits);
    }
}

