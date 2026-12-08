public class InstituteService {
    InstituteDAO dao;
    InstituteService(InstituteDAO dao){this.dao=dao;}

    void addStudent(Student s)throws Exception{dao.addStudent(s);}
    void addCourse(Course c)throws Exception{dao.addCourse(c);}
    void students()throws Exception{
        dao.loadStudents();
        for(Student s:dao.students)s.display();
    }
    void courses()throws Exception{
        dao.loadCourses();
        for(Course c:dao.courses.values())c.display();
    }
    void search(int id){dao.search(id);}
    void update(int id,String p,String d)throws Exception{dao.update(id,p,d);}
    void delete(int id)throws Exception{dao.delete(id);}
    void enroll(Enrollment e)throws Exception{dao.enroll(e);}
    void enrolled()throws Exception{dao.enrolledStudents();}
    void pending()throws Exception{dao.pendingFees();}
    void collected()throws Exception{dao.collected();}
}
