public class MainClass {
    public static void main(String[] args) {
        /* DataType variableName = valueOfTheVaRIABLE;
         * RULE-1: Inside a method, constructor, or block
         */
        final int MY_SSN = 123445674;

        String city = "Boston"; //can contain any character.
        int num = 20; //whole number - negative/positive
        double price = 40.1; //it can contain only decimal values
        boolean isSaturday = false; //can contain true
        char initial = 'n';


        // Java uses camelCase for variable names : we capitalize first letter of each word
        String myName; //This is camel case
        String UPPER_SNAKE_CASE; //This is snake case
        String name = "Adam";
        int age = 254;
        double height = 167.1;


        Class2 class2 = new Class2(); //create object/variable of the class2: instance variable
        Class3 class3 = new Class3();

        Functions functions = new Functions(); //the word 'function' is called a reference variable
        functions.gradeStudents(90);
        functions.gradeStudents(80);
        functions.gradeStudents(75);
        functions.gradeStudents(10);
        functions.gradeStudents(100);
        functions.gradeStudents(120);

        //System.out.println(functions.gradeStudents(90));
        //String grade1 = functions.gradeStudents(80);
        //System.out.println(grade1);


        Operators operators = new Operators();
        int divideNum = operators.divideFunction(30,10);
        //System.out.println(divideNum);

        int multiplyNum = operators.multiplicationFunction(10,8,3);
        //System.out.println(multiplyNum);

        String[] students = {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"};
        int[] grades = {90, 88, 91, 98, 99};

        int sizeOfStudentArray = students.length;
        System.out.println("Number of students in the class is " + sizeOfStudentArray);

        for(int i=0; i<sizeOfStudentArray; i++){
            //System.out.println(students[i] + " Scored " + grades[i]);
            System.out.println("Student no: " + (i+1) + " is " + students[i]);
        }

        Vehicle vehicle = new Vehicle("BMW","Black","X7");
        Vehicle vehicle1 = new Vehicle("BMW","Blue","i8",2024);
        Vehicle vehicle2 = new Vehicle("Honda","Blue","Pilot");

        vehicle.introduceYourVehicle();
        vehicle1.introduceYourVehicle();
        vehicle2.introduceYourVehicle();

        ElectricVehicle electricVehicle = new ElectricVehicle("Battery","itCanFly",false,
                new String[]{"wheel", "headlight", "steeringWheel"});

    }


}
