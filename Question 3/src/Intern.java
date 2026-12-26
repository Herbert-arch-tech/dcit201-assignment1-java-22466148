//Name: Asiedu Herbert Kweku   ID: 22466148   Q3

public class Intern extends Employee{
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
