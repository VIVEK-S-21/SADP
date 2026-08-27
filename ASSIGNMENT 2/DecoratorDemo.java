import java.io.*;

class LowerCaseReader extends FilterReader {

    public LowerCaseReader(Reader in) {
        super(in);
    }

    public int read() throws IOException {
        int ch = super.read();

        if (ch != -1) {
            ch = Character.toLowerCase((char) ch);
        }

        return ch;
    }
}

public class DecoratorDemo {
    public static void main(String[] args) throws IOException {

        LowerCaseReader reader = new LowerCaseReader(new FileReader("input.txt"));

        int ch;

        System.out.println("Output:");

        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }

        reader.close();
    }
}

/* The Decorator Design Pattern is a structural blueprint 
that lets you dynamically add new behavior or features to 
an object by wrapping it inside a special "decorator" class, 
without changing the original class's code */

/* Think of it like buying a basic Plain Coffee and wrapping 
it with a Milk Decorator, then wrapping that with a Sugar Decorator. 
Each layer wraps the previous one and adds its own logic (like updating the price or description). */

