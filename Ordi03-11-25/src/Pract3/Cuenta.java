package Pract3;
public class Cuenta {
    private int id;
    private double balanceCuenta; 
    private double annualInterestRate;

public Cuenta () {      
    this.id = 0;
    this.balanceCuenta = 0;
    this.annualInterestRate = 0;
}
public Cuenta (int id, double balanceCuenta) {
    this.id = id;
    this.balanceCuenta = balanceCuenta;
    this.annualInterestRate = 0;
}


public void getId (int id){
    this.id = id; 
}
public void getBalanceCuenta (double balanceCuenta){
    this.balanceCuenta = balanceCuenta;
}

public void getAnnualInterestRate ( double annualInterestRate){
    this.annualInterestRate = annualInterestRate;
}

public int setId ()       
{
    return id;
}

public double setBalanceCuenta (){ 
    return balanceCuenta;
}

public double setAnnualInterestRate() {
    return annualInterestRate;
}
 
public double getMonthlyInterestRate (double monthlyInterestRate, double balanceCuenta, double annualInterestRate){
//this.balanceCuenta = balanceCuenta;
this.annualInterestRate = annualInterestRate;

    monthlyInterestRate = (annualInterestRate / 12) /100;
    return monthlyInterestRate;
}

public double getMonthlyInterest(double balanceCuenta, double monthlyInterestRate, double monthlyInterest){
monthlyInterest = balanceCuenta * monthlyInterestRate; 
return monthlyInterest; 
}

public void withdraw ( double amount){
    balanceCuenta -= amount;
}

public void deposit ( double amount){
    balanceCuenta += amount;    
}
}

