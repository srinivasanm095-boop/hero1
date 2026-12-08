public class Enrollment {
    private int studentId,courseId;
    private double amountPaid;

    public Enrollment(int studentId,int courseId,double amountPaid) {
        this.studentId=studentId;
        this.courseId=courseId;
        this.amountPaid=amountPaid;
    }
    public int getStudentId(){return studentId;}
    public int getCourseId(){return courseId;}
    public double getAmountPaid(){return amountPaid;}
}
