package Pract3;
public class App {
    public static void main(String[] args) throws Exception {

        Cuenta prueba = new Cuenta (1122, 20000);
        prueba.getAnnualInterestRate(4.5);
        double monthlyInterestRate = 0; 

        monthlyInterestRate = prueba.getMonthlyInterestRate(monthlyInterestRate, prueba.setBalanceCuenta(), prueba.setAnnualInterestRate());
        double monthlyInterest = 0; 
        monthlyInterest = prueba.getMonthlyInterest(prueba.setBalanceCuenta(), monthlyInterestRate, monthlyInterest);   
        prueba.withdraw(2500);  
        prueba.deposit(3000);  
        System.out.println("El saldo actual de la cuenta es: " + prueba.setBalanceCuenta());
        System.out.println("El interes mensual es: " + monthlyInterest);    




    }
}
