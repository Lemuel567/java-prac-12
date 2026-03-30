package lem;

public class NY extends Tax {
    public double st_tax(double income){
        if(income > 50000){
            this.rate = 8;
        }
        else{
            this.rate = 6;
        }

        this.state_tax = this.rate * income * 0.01;

        return this.state_tax;


    }


}
