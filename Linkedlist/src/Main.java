//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ManagerToList list1 = new ManagerToList();
        list1.add("Apple");
        list1.add("Pear");
        list1.add("Strawberry");
        list1.add("Banana");
        list1.toList();
        /*list1.delete("Apple");
        list1.toList();*/
        list1.delete("Pear");
        list1.toList();




    }
}