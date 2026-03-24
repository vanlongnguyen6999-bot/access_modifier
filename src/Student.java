public class Student {
    private int rollno;
    private String name;
    private static String college = "BBIDT";
    static void change(){
        college = "CODEGYM";
    }
    Student(int r, String n){
        rollno = r;
        name = n;
    }
    void display(){
        System.out.println(rollno + " " + name + " " + college);
    }
}
