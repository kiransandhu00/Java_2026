package May19;

public class MainStud {
    static void main() {
        Stud s1=new Stud();
        s1.setDetails( "kiran",90,80,78);
        System.out.println(s1.getAverage());
        System.out.println(s1.getLetterGrade());
        System.out.println(s1.printDetails());
    }
}
