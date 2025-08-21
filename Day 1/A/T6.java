public class T6 {
    public static void main(String[] args) {
        int a = 3;
        int b = 30;
        

        
        for (int i = a; i <= b; i++) {
            int count = 0;
            
            for (int j = 2; j <= i/2; j++) {
                if (i % j == 0) {
                    count++;
                    break; 
                }
            }
            
            if (count == 0 && i > 1) {
                System.out.print(i + " ");
            }
        }
    }
}