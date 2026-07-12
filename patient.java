public class patient extends Hosbitialusers{
      private String medical;
      private String eattime;
      private String disease;
    public patient(String name, int id, String email, long phone,int age) {
        super(name, id, email, phone,age);
    }

    public void setMedical(String medical) {
        this.medical = medical;
    }

    public String getMedical() {
        return medical;
    }

    public void setEattime(String eattime) {
        this.eattime = eattime;
    }

    public String getEattime() {
        return eattime;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }

    @Override
    public String toString() {
        return super.toString()+
                ",medical"+medical + '\''+
                ",eat time"+eattime+ '\''+
                ",disease"+disease+'\'';
    }
}
