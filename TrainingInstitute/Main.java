import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args)throws Exception {
        Scanner s=new Scanner(System.in);
        Connection c=DBConnection.getConnection();
        InstituteDAO dao=new InstituteDAO(c);
        InstituteService service=new InstituteService(dao);
        dao.loadStudents();dao.loadCourses();

        while(true){
            System.out.println("\n1.Add Student 2.Add Course 3.Students 4.Courses");
            System.out.println("5.Search 6.Update 7.Delete 8.Enroll");
            System.out.println("9.Enrolled Students 10.Pending Fees 11.Collected 12.Exit");
            int op=s.nextInt();
            if(op==12)break;

            switch(op){
                case 1:
                    System.out.print("Name Email Phone Department: ");
                    service.addStudent(new Student(0,s.next(),s.next(),s.next(),s.next()));
                    break;
                case 2:
                    System.out.print("Course Fee Duration: ");
                    service.addCourse(new Course(0,s.next(),s.nextDouble(),s.nextInt()));
                    break;
                case 3:service.students();break;
                case 4:service.courses();break;
                case 5:
                    System.out.print("Student ID: ");service.search(s.nextInt());break;
                case 6:
                    System.out.print("ID Phone Department: ");
                    service.update(s.nextInt(),s.next(),s.next());break;
                case 7:
                    System.out.print("Student ID: ");service.delete(s.nextInt());break;
                case 8:
                    System.out.print("Student ID Course ID Amount Paid: ");
                    service.enroll(new Enrollment(s.nextInt(),s.nextInt(),s.nextDouble()));break;
                case 9:service.enrolled();break;
                case 10:service.pending();break;
                case 11:service.collected();break;
                default:System.out.println("Invalid choice");
            }
        }
        c.close();s.close();
    }
}
