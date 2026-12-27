public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000),
            new HourlyEmployee("Kojo Asare", "ST002", 25, 180),
            new CommissionEmployee("Akua Boateng", "ST003",
                    3000, 20000, 0.05),
            new Intern("Yaw Owusu", "ST004")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("%n10%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));
                
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }        
}
