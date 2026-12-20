package AdvancedJava.JavaGenerics;

import java.util.Arrays;

class SelfArrayList <Self extends Number> {
    private Object [] data;
    /* When using Generics, we cannot initialize the array with a dedicated primitive type!
       * And, generic name given itself is not a type
       * and causes, type-erasure during compile time, hence we cannot initialize it with that too
       * Hence, we use the Object class! as it is a universal parent class and handles all the type of data! */

    private int DefaultSize = 10;
    private int index = 0;

    public SelfArrayList() {
        data = new Object[DefaultSize];
    }

    public void add(Self val){
        if(isFull()){
            resize();
        }

        data[index++] = val;
    }

    private boolean isFull(){
        return (index == data.length);
    }

    private void resize(){
        Object [] temp = new Object[data.length * 2];

        for(int i = 0; i < index; i++ ){
            temp[i] = data[i];
        }

        data = temp;
    }

    public Self remove(){
        Self removed = (Self) data[--index];
        /* Type casting it here because we are not working with the data structure of Object type rather the type
           - of which the generic is given as! hence we used generic to typecast it!  */
        return removed;
    }

    public Self get(int ind){
        return (Self) data[ind];
    }

    public int size(){
        return index;
    }

    public void set(int ind, Self elem){
        data[ind] = elem;
    }

    @Override
    public String toString() {
        return "ArrayList {" +
                "data=" + Arrays.toString(data) +
                ", DefaultSize=" + DefaultSize +
                ", index=" + index +
                '}';
    }
}
public class JG02_CustomArrayList {
    public static void main(String[] args) {
        SelfArrayList<Integer> list = new SelfArrayList<>();
        list.add(10);
        list.add(150);
        list.add(20);
        list.add(30);
        list.add(50);
        list.remove();

        System.out.println(list.toString());

        SelfArrayList<Number> list2 = new SelfArrayList<>();
        list2.add(10);
        list2.add(10f); // Float as a Number
        list2.add(10d); // Double as a Number

        System.out.println(list2.toString());




        /* =======================================
            Now, To enable the arraylist made - supports all type of data
            - Java Generics comes into play

            - Original ArrayList by java also works on this!
            ======================================   */

        /* Java Generics allow us to provide a parameterised type of data!  */

        /* =========================
            BOUNDED TYPE PARAMETERS
           =========================

           SelfArrayList<Self extends Number> declares a type parameter named Self
           and restricts it to Number or one of its subclasses (such as Integer,
           Float, or Double). This is not a wildcard; wildcards use '?'.
         */
    }
}
