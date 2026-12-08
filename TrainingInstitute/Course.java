public class Course {
    private int id,duration;
    private String name;
    private double fee;

    public Course(int id,String name,double fee,int duration) {
        this.id=id;
        this.name=name;
        this.fee=fee;
        this.duration=duration;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public double getFee(){return fee;}
    public int getDuration(){return duration;}
    public void display(){
        System.out.println(id+" "+name+" "+fee+" "+duration+" months");
    }
}
