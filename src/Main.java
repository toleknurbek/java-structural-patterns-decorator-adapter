public class Main {
    public static void main(String[] args) {
        Beverage b1 = new Latte();
        b1 = new Milk(b1);
        b1 = new Sugar(b1);
        System.out.println(b1.getDescription() + " : " + b1.cost());

        Beverage b2 = new Espresso();
        b2 = new WhippedCream(b2);
        b2 = new Sugar(b2);
        b2 = new Sugar(b2);
        System.out.println(b2.getDescription() + " : " + b2.cost());
    }
}