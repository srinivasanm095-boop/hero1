import java.sql.*;
import java.util.*;

public class InstituteDAO {
    Connection c;
    public ArrayList<Student> students=new ArrayList<>();
    public HashMap<Integer,Course> courses=new HashMap<>();

    InstituteDAO(Connection c){this.c=c;}

    public void addStudent(Student s)throws Exception {
        PreparedStatement p=c.prepareStatement(
            "insert into students(student_name,email,phone,department) values(?,?,?,?)");
        p.setString(1,s.getName());p.setString(2,s.getEmail());
        p.setString(3,s.getPhone());p.setString(4,s.getDepartment());
        p.executeUpdate();loadStudents();
    }

    public void addCourse(Course x)throws Exception {
        PreparedStatement p=c.prepareStatement(
            "insert into courses(course_name,course_fee,duration) values(?,?,?)");
        p.setString(1,x.getName());p.setDouble(2,x.getFee());
        p.setInt(3,x.getDuration());p.executeUpdate();loadCourses();
    }

    public void loadStudents()throws Exception {
        students.clear();
        ResultSet r=c.createStatement().executeQuery("select * from students");
        while(r.next())students.add(new Student(r.getInt(1),r.getString(2),
            r.getString(3),r.getString(4),r.getString(5)));
    }

    public void loadCourses()throws Exception {
        courses.clear();
        ResultSet r=c.createStatement().executeQuery("select * from courses");
        while(r.next()){
            Course x=new Course(r.getInt(1),r.getString(2),r.getDouble(3),r.getInt(4));
            courses.put(x.getId(),x);
        }
    }

    public void search(int id) {
        for(Student s:students)
            if(s.getId()==id){s.display();return;}
        System.out.println("Student not found");
    }

    public void update(int id,String phone,String dept)throws Exception {
        PreparedStatement p=c.prepareStatement(
            "update students set phone=?,department=? where student_id=?");
        p.setString(1,phone);p.setString(2,dept);p.setInt(3,id);
        System.out.println("Updated: "+p.executeUpdate());loadStudents();
    }

    public void delete(int id)throws Exception {
        PreparedStatement p=c.prepareStatement("delete from students where student_id=?");
        p.setInt(1,id);
        try{
            System.out.println("Deleted: "+p.executeUpdate());loadStudents();
        }catch(SQLException e){
            System.out.println("Cannot delete: student has enrollments or another database constraint failed");
        }
    }

    public void enroll(Enrollment e)throws Exception {
        c.setAutoCommit(false);
        try{
            Course x=courses.get(e.getCourseId());
            boolean found=false;
            for(Student s:students)if(s.getId()==e.getStudentId())found=true;
            if(!found||x==null||e.getAmountPaid()<0||e.getAmountPaid()>x.getFee())
                throw new Exception("Invalid student, course or payment");
            PreparedStatement p=c.prepareStatement(
                "insert into enrollments(student_id,course_id,amount_paid,enrollment_status) values(?,?,?,?)");
            p.setInt(1,e.getStudentId());p.setInt(2,e.getCourseId());
            p.setDouble(3,e.getAmountPaid());
            p.setString(4,e.getAmountPaid()==x.getFee()?"Paid":"Pending");
            p.executeUpdate();c.commit();
            System.out.println("Enrollment successful");
        }catch(Exception e1){
            c.rollback();System.out.println("Enrollment failed: "+e1.getMessage());
        }finally{c.setAutoCommit(true);}
    }

    public void enrolledStudents()throws Exception {
        String q="select s.student_name,c.course_name from enrollments e "+
            "join students s on e.student_id=s.student_id "+
            "join courses c on e.course_id=c.course_id";
        ResultSet r=c.createStatement().executeQuery(q);
        while(r.next())System.out.println(r.getString(1)+" - "+r.getString(2));
    }

    public void pendingFees()throws Exception {
        String q="select s.student_name,c.course_name,c.course_fee-e.amount_paid as pending "+
            "from enrollments e join students s on e.student_id=s.student_id "+
            "join courses c on e.course_id=c.course_id where e.amount_paid<c.course_fee";
        ResultSet r=c.createStatement().executeQuery(q);
        while(r.next())System.out.println(r.getString(1)+" "+r.getString(2)+" Pending: "+r.getDouble(3));
    }

    public void collected()throws Exception {
        String q="select c.course_name,sum(e.amount_paid) from courses c "+
            "left join enrollments e on c.course_id=e.course_id group by c.course_id,c.course_name";
        ResultSet r=c.createStatement().executeQuery(q);
        while(r.next())System.out.println(r.getString(1)+" Collected: "+r.getDouble(2));
    }
}
