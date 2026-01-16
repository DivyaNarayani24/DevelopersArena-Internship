public class Student {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public void setName(String name) {
        this.name = name;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getContact() {
        return contact;
    }

    public boolean setAge(int age){
        if(age>0) {
            this.age=age;
            return true;
        }
        else return false;
    }
    public boolean setGrade(double grade){
        if(grade >=0 && grade <=100){
            this.grade=grade;
            return true;
        }
        return false;
    }
}
