
class Student_Main
{
    public static void main(String[] args)
    {
        Student_Class s1 = new Student_Class();
        Student_Class  s2 = new Student_Class();
        Student_Class  s3 = new Student_Class();

        s1.studentName = "Gnaneswara";
        s1.rollNumber = 101;
        s1.branch = "BCA";
        s1.cgpa = 8.4;

        s2.studentName = "Rahul";
        s2.rollNumber = 102;
        s2.branch = "B.Sc Computer Science";
        s2.cgpa = 8.1;

        s3.studentName = "Priya";
        s3.rollNumber = 103;
        s3.branch = "BCA";
        s3.cgpa = 9.0;

        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println();

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}