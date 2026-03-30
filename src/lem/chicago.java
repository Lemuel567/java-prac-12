package lem;

public class chicago extends Tax{
    public double st_tax(double income){

        this.rate = 6.5;
        this.state_tax = this.rate * income * 0.01;

        return this.state_tax;


    }

}
