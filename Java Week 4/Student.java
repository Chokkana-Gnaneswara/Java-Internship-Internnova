public class Student
{
    private int studentId;
    private String studentName;
    private String course;
    private int age;

    public Student(int studentId, String studentName, String course, int age)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.age = age;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public String getCourse()
    {
        return course;
    }

    public int getAge()
    {
        return age;
    }
}
