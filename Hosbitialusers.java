public class Hosbitialusers {
    protected String name;
    protected  int id;
    protected  String email;
    protected  long phone;
    protected int age;

    public Hosbitialusers(String name,int id,String email,long phone,int age)
    {
        this.name=name;
        this.email=email;
        this.id=id;
        this.phone=phone;
        this.age=age;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long  getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", email='" + email + '\'' +
                ", phone=" + phone +
                ",age"+ age;
    }
}
