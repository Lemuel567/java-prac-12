package lem;

public class entry {
    public static void main(String[] args) {

        input enter = new input();
        NY first = new NY();
        double func1 = enter.inputs();
        double func2 = enter.salary();

        if (func1 == 1) {
            double func3 = first.st_tax(func2);
            System.out.println("Your state tax is: " + "$" + func3);

        }


    }
}
