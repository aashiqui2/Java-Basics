public abstract class Parent {
    public Parent()
    {
        System.out.println("I am constructor from parent");
    }
    public void getLoan() {
        System.out.println("Getting Loan");

    }
    public abstract void repay();

}