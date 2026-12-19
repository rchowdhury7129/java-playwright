public class MainClass2 {
    public static void main(String[] args) {

        MainClass2 object1 = new MainClass2();

        boolean isEvenResult = object1.isEven(25);

        if(isEvenResult){
            System.out.println("this is a even number");
        }
        else{
            System.out.println("this is a odd number");
        }
    }

    public boolean isEven(int inputNum){
        if(inputNum % 2 == 0) {
            return true;
        }
        else{
            return false;
        }
    }
}
