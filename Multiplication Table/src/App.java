public class App {
    public static void main(String[] args) throws Exception {
        

        for(int x = 1, res = 0; x <= 10; x++) {
            for(int y = 0; y<= 10; y++){
            res = x * y;
            System.out.println(x + " X " + y +  " = " + res);
            }
     System.out.println();
        }
    }
}
