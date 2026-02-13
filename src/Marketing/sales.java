package Marketing;

import General.employee;
import java.util.Scanner;

public class sales extends employee {

    public sales(int id, String name) {
        super(id, name);
    }

    public double tallowance(double totalEarn) {
        return 0.05 * totalEarn;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee id and name: ");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();

        sales s = new sales(id, name);

        double earn = s.earnings(basic);
        double ta = s.tallowance(earn);

        double total = earn + ta;

        System.out.println("The emp id of the employee is " + s.getEmpId());
        System.out.println("The total earning is " + total);
    }
}
