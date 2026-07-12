public class doctor  extends Hosbitialusers{
   private int departementid;
   private String departementname;
    private double salary;
    private double bouns;

    public doctor(String name, int id, String email, long phone,int age,int departementid, String departementname,double salary
    , double bouns) {
        super(name, id, email, phone,age);
        this.departementid=departementid;
        this.departementname=departementname;
        this.salary=salary;
        this.bouns=bouns;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setDepartementid(int departementid) {
        this.departementid = departementid;
    }

    public int getDepartementid() {
        return departementid;
    }

    public void setDepartementname(String departementname) {
        this.departementname = departementname;
    }

    public String getDepartementname() {
        return departementname;
    }

    public void setBouns(double bouns) {
        this.bouns = bouns;
    }

    public double getBouns() {
        return bouns;
    }

    @Override
    public String toString() {
        return super.toString()+
                ", department='" +departementid  + '\'' +
                ", department='" +departementname  + '\'' +
                ", salary=" + salary +
                ", bonus=" + bouns +
                '}';
    }
}
