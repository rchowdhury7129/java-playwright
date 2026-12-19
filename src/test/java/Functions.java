public class Functions {

    public String gradeStudents(int score) {

        if (score >= 70 && score < 80) {
            return "grade: C ";
            //System.out.println("grade: C ");
        }
        else if(score >= 80 && score < 90) {
            return "grade: B";
            //System.out.println("grade: B ");
        }
        else if(score >= 90 && score < 100){
            return "grade: A";
            //System.out.println("grade: A ");
        }
        else if(score == 100){
            return "grade: A+";
            //System.out.println("grade: A+ ");
        }
        else if(score > 100){
            return "Invalid! Score is out of scope";
            //System.out.println("Invalid! Score is out of scope");
        }
        else if(score == 10 || score == 69){
            return "Either way you failed";
            //System.out.println("Either way you failed");
        }
        else {
            return "Fail";
            //System.out.println("Fail");
        }
    }
}
