package May19;

public class Stud {
    String name  ;
    double grade1  ;
    double grade2 ;
    double grade3 ;
    double letterGrade;
    double Average;

    void setDetails(String inputName, double inputGrade1, double inputGrade2, double inputGrade3){
         name = inputName;
         grade1=inputGrade1;
        grade2=inputGrade2;
        grade3=inputGrade3;

    }

    double getAverage(){
        return(grade1+grade2+grade3)/3;
    }

    double getLetterGrade() {
        if (Average >= 90) {
            System.out.println ("Grade is A");
        }else if (Average<=80){
            System.out.println("Grade is B");
        }else{
            System.out.println("fail");
        }


        return Average;
    }
    Object printDetails(){

        return name;

    }
}
