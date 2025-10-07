class Animal {
  /*  Animal() {
      System.out.println("Hi msg");
   } */

   Animal(String msg) {
      System.out.println(msg);
   }

   public void displayInfo() {
      System.out.println("I am an animal.");
   }
}

class Dog extends Animal {
   Dog(String msg)
   {
      super("welcome");
   }
   @Override
   public void displayInfo() {
      System.out.println("I am a dog.");
   }
}

class Main {
   public static void main(String[] args) {
      // Dog d1 = new Dog();
      Dog d1 = new Dog("fluffy");
      d1.displayInfo();
   }
}