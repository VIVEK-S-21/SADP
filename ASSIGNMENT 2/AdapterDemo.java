import java.util.*;

// Adapter Class
class EnumerationAdapter implements Iterator<String> {

    private Enumeration<String> enumeration;

    public EnumerationAdapter(Enumeration<String> enumeration) {
        this.enumeration = enumeration;
    }

    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    public String next() {
        return enumeration.nextElement();
    }
}

public class AdapterDemo {
    public static void main(String[] args) {

        Vector<String> list = new Vector<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        Enumeration<String> e = list.elements();

        // Using Adapter
        Iterator<String> iterator = new EnumerationAdapter(e);

        System.out.println("Elements:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}

/* An Adapter pattern for an Enumeration-to-Iterator acts like a power 
plug converter, allowing old code that speaks Enumeration to 
work with new code that expects an Iterator. */

/* The Adapter pattern for Enumeration and Iterator is a design tool that 
translates an old Java Enumeration interface so it can work with modern 
code that expects an Iterator.

The Problem It Solves
 - Old Way (Enumeration): Uses methods like hasMoreElements() and nextElement().
 - New Way (Iterator): Uses methods like hasNext(), next(), and remove().
 - If you have an old library giving you an Enumeration, but your new code 
   only accepts an Iterator, your code will break. The Adapter wraps the 
   old object and translates the new method calls into the old ones. */

/* "The adapter converts the Enumeration object into an Iterator, 
allowing the program to use hasNext() and next() to print all the elements stored in the Vector." */