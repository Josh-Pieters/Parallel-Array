import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        int SIZE = 3;
        Scanner sc = new Scanner(System.in);
        String[] ITEMS = {"Pencil", "Rubber", "Paintbrush"};
        int[] PRICES = {3, 5, 10};
        String foundIt, item, price = "";
        int sub = 0;
        System.out.println("Enter item to search for: (Pencil, Rubber, Paintbrush) ");
        item = sc.nextLine();
        foundIt = "N";
        while (sub < SIZE)
        {
            if (item.equals(ITEMS[sub]))
            {
                foundIt = "Y";
                price = String.valueOf(PRICES[sub]);
            }
            sub++;
        }
        if (foundIt.equals("Y"))
        {
            System.out.println("The price is: R" + price);
        }
        else
        {
            System.out.println("Item not found");
        }
    }
}