// Q.4

class Bank {
    double rate = 5.0;
    static class InterestCalculator {
        static double calculateSimpleInterest(double principal, double time, double rate) {
            return (principal * time * rate) / 100;
        }
    }

    public static void main(String[] args) {
        double si = InterestCalculator.calculateSimpleInterest(1000, 2, 5);
        System.out.println("Simple Interest = " + si);
        Bank bank = new Bank();
        System.out.println("Bank Rate = " + bank.rate);
    }
}
