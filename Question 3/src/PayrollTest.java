//Name: Asiedu Herbert Kweku   ID: 22466148   Q3



public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akosua Asante", "S001", 4000),
                new HourlyEmployee("Kwame Ofori", "H002", 20, 170),
                new CommissionEmployee("Efua Owusu", "C003", 1500, 20000, 0.05),
                new Intern("Yaw Darko", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[1];
        System.out.printf("Default bonus for %s: GHS %.2f%n",
                chosen.getName(), Payroll.calculateBonus(chosen));
        System.out.printf("15%% bonus for %s: GHS %.2f%n%n",
                chosen.getName(), Payroll.calculateBonus(chosen, 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
