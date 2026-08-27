import java.util.ArrayList;
import java.util.Iterator;

// Menu Item
class MenuItem {

    String name;
    String description;
    boolean vegetarian;
    double price;

    public MenuItem(String name, String description,
                    boolean vegetarian, double price) {

        this.name = name;
        this.description = description;
        this.vegetarian = vegetarian;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public double getPrice() {
        return price;
    }
}

// Menu interface
interface Menu {
    Iterator<MenuItem> createIterator();
}

// Breakfast Menu
class BreakfastMenu implements Menu {

    private ArrayList<MenuItem> menuItems;

    public BreakfastMenu() {
        menuItems = new ArrayList<>();

        addItem("Idli",
                "Steamed rice cakes",
                true,
                40);

        addItem("Dosa",
                "Crispy South Indian dosa",
                true,
                60);

        addItem("Egg Sandwich",
                "Egg sandwich with toast",
                false,
                80);
    }

    public void addItem(String name, String description,
                        boolean vegetarian, double price) {

        MenuItem menuItem =
                new MenuItem(name, description, vegetarian, price);

        menuItems.add(menuItem);
    }

    public Iterator<MenuItem> createIterator() {
        return menuItems.iterator();
    }
}

// Lunch Menu
class LunchMenu implements Menu {

    private MenuItem[] menuItems;
    private int numberOfItems = 0;

    public LunchMenu() {

        menuItems = new MenuItem[5];

        addItem("Veg Thali",
                "Rice, dal, vegetables and roti",
                true,
                150);

        addItem("Paneer Rice",
                "Rice with paneer",
                true,
                130);

        addItem("Chicken Biryani",
                "Chicken biryani with raita",
                false,
                180);
    }

    public void addItem(String name, String description,
                        boolean vegetarian, double price) {

        MenuItem menuItem =
                new MenuItem(name, description, vegetarian, price);

        if (numberOfItems >= menuItems.length) {
            System.out.println("Menu is full");
        } else {
            menuItems[numberOfItems] = menuItem;
            numberOfItems++;
        }
    }

    public Iterator<MenuItem> createIterator() {
        return new LunchMenuIterator(menuItems);
    }
}

// Iterator for array
class LunchMenuIterator implements Iterator<MenuItem> {

    private MenuItem[] items;
    private int position = 0;

    public LunchMenuIterator(MenuItem[] items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        if (position >= items.length || items[position] == null) {
            return false;
        }

        return true;
    }

    @Override
    public MenuItem next() {
        MenuItem item = items[position];
        position++;
        return item;
    }
}

// Dinner Menu
class DinnerMenu implements Menu {

    private ArrayList<MenuItem> menuItems;

    public DinnerMenu() {

        menuItems = new ArrayList<>();

        addItem("Roti Paneer",
                "Roti with paneer curry",
                true,
                120);

        addItem("Veg Pulao",
                "Rice cooked with vegetables",
                true,
                110);

        addItem("Chicken Curry",
                "Chicken curry with rice",
                false,
                200);
    }

    public void addItem(String name, String description,
                        boolean vegetarian, double price) {

        MenuItem menuItem =
                new MenuItem(name, description, vegetarian, price);

        menuItems.add(menuItem);
    }

    public Iterator<MenuItem> createIterator() {
        return menuItems.iterator();
    }
}

// Waitress
class Waitress {

    Menu breakfastMenu;
    Menu lunchMenu;
    Menu dinnerMenu;

    public Waitress(Menu breakfastMenu,
                    Menu lunchMenu,
                    Menu dinnerMenu) {

        this.breakfastMenu = breakfastMenu;
        this.lunchMenu = lunchMenu;
        this.dinnerMenu = dinnerMenu;
    }

    public void printMenu() {

        printMenu(breakfastMenu.createIterator(), "BREAKFAST MENU");
        printMenu(lunchMenu.createIterator(), "LUNCH MENU");
        printMenu(dinnerMenu.createIterator(), "DINNER MENU");
    }

    private void printMenu(Iterator<MenuItem> iterator,
                           String title) {

        System.out.println("\n===== " + title + " =====");

        while (iterator.hasNext()) {

            MenuItem item = iterator.next();

            System.out.println(item.getName()
                    + " - Rs." + item.getPrice());

            System.out.println("  " + item.getDescription());

            if (item.isVegetarian()) {
                System.out.println("  Vegetarian");
            }
        }
    }
}

// Main class
public class MenuTestDrive {

    public static void main(String[] args) {

        Menu breakfast = new BreakfastMenu();
        Menu lunch = new LunchMenu();
        Menu dinner = new DinnerMenu();

        Waitress waitress =
                new Waitress(breakfast, lunch, dinner);

        waitress.printMenu();
    }
}