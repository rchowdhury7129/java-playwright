public class Operators {

    //java operators: =, +, *, / (kind 1)
    //logical operator: &&, || (AND & OR)
    //Comparison: ==, !=, >, <, >=, <=

    //Learning conditionals in java: if, else, else if, statements

    public void ifElsePractice(){


        int age = 20;
        if(age >= 18){
            System.out.println("you are an adult");
        }
        else if(age < 18 && age > 12){
            System.out.println("you are a teen");
            System.out.println("give him a chocolate");
        }
        else{
            System.out.println("your age is beyond range");
        }


        String myCountryName;
        myCountryName = "USA";
        if(myCountryName == "USA"){
            System.out.println("My country name is " + myCountryName);
        }

    }

    public int multiplicationFunction(int n1, int n2, int n3){
        int results;
        return n1 * n2 * n3;
        //System.out.println(n1 * n2 * n3);
    }


    public int divideFunction(int num1, int num2){
        return num1/num2;
        //System.out.println(num1/num2);
    }



    public void printer(String year){
        System.out.println("The year is " + year);
    }
}

