package homework.employee;
import java.util.Scanner;
public class DepartmentTest {
    public static void main(String[] args) {
        Department[] values = Department.values();
        for (Department value : values) {
            System.out.println(value);
        }
        System.out.println("Please choose language");
        Scanner scanner = new Scanner(System.in);

        String langStr = scanner.nextLine();

        try {

            Department.valueOf(langStr);

        }catch (IllegalArgumentException e){

            System.out.println("Wrong course");

        }

    }
    }



