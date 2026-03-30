package lem;
import java.util.Scanner;

public  class input {

    Scanner acceptor = new Scanner(System.in);
    public int inputs() {
        System.out.print("ENTER YOUR STATE NUMBER: ");
       int state_no = acceptor.nextInt();
        return state_no;

    }

    public double salary(){
        System.out.print("ENTER YOUR SALARY: ");
       double amount = acceptor.nextDouble();
        return amount;
    }


}