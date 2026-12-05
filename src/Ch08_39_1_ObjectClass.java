public class Ch08_39_1_ObjectClass {

    /* Object class is the root superclass of entire java hierarchy
       - Every class in java inherits this object class!
       - Even though java doesn't support multiple inheritance but Object class is inherited indirectly
         by the Parent Class!  */

    // Object class methods

    @Override
    public int hashCode() {
        return super.hashCode();
    }
    // Used in Hash-function and gives a number representation to Objects!
    // Implemented in main to show hash value!

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
    // Equals - .equals() method to compare objects!
    // == -> checks the reference and .equals() -> compare the value

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    // Used to create a field by field copy of an existing object!

    /* Finalize() and toString() methods are also inherited which are already covered!
       1. Finalize() marks the method as finalize and hence the instructions cannot be overridden!
       2. toString() is used to convert any query given to a String in order to print and use it! */

    public static void main(String[] args) {
        Ch08_39_1_ObjectClass obj = new Ch08_39_1_ObjectClass();
        System.out.println("The hash value of the object is: " + obj.hashCode());
    }
}
