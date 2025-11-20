import java.io.*;
import java.util.*;

class Item
{
    String name;
    double price;
    int qty;

    Item(String n, double p, int q)
    {
        name = n;
        price = p;
        qty = q;
    }
}

public class BillingFile 
{
    public static void main(String[] args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);
        List<Item> list = new ArrayList<>();

        // Ask for customer name
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        System.out.println("Enter:  name   price   quantity");

        for(int i = 0; i < n; i++) 
        {
            String name = sc.next();
            double price = sc.nextDouble();
            int qty = sc.nextInt();
            list.add(new Item(name, price, qty));
        }

        FileWriter fw = new FileWriter("bill.txt",true);
        double total = 0;

        // Writing header including customer name
        fw.write("------ BILL ------\n");
        fw.write("Customer Name: " + customerName + "\n\n");
        fw.write(String.format("%-10s %-6s %-8s %-8s\n", "Name", "Qty", "Price", "Amount"));

        // Console output
        System.out.println("\n------ BILL ------");
        System.out.println("Customer Name: " + customerName);
        System.out.printf("%-10s %-6s %-8s %-8s\n", "Name", "Qty", "Price", "Amount");

        for(Item it : list) 
        {
            double amt = it.price * it.qty;
            total += amt;

            fw.write(String.format("%-10s %-6d %-8.2f %-8.2f\n", it.name, it.qty, it.price, amt));
            System.out.printf("%-10s %-6d %-8.2f %-8.2f\n", it.name, it.qty, it.price, amt);
        }

        fw.write("\nTotal Amount: " + total);
        fw.close();

        System.out.println("\nTotal Amount: " + total);
    }
}