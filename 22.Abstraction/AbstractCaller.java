public  class AbstractCaller extends Parent {

    public AbstractCaller() {
        System.out.println("i am constructor in AbstractClass");
    }

    public static void main(String[] args) {
        //! we cannot create object for abstract class or the class cannot be instantiated. 
        AbstractCaller pp = new AbstractCaller();
        pp.getLoan();
        pp.repay();
    }

    @Override
    public void repay() {
        System.out.println("I pay behalf of my parent");
    }

}

//! should give same method signature as
//! public abstract void repay(); otherwise weaker access privilage


