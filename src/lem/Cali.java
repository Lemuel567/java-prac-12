package lem;

public class Cali extends Tax{

    public double st_tax(double income){
        if(income > 60000){
            this.rate = 9;
        }
        else{
            this.rate = 7;
        }

        this.state_tax = this.rate * income * 0.01;

        return this.state_tax;


    }

}
