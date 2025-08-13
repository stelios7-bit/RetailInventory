package com.servlet;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import com.dao.RetailDAO;
import com.entity.Retail;

public class InventoryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RetailDAO dao = new RetailDAO();

        while (true) {
            System.out.println("\nMENU");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Remove Product");
            System.out.println("4. View All Products");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); 
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter manufacturing date (yyyy-mm-dd): ");
                    String mfg = sc.nextLine();
                    System.out.print("Enter expiry date (yyyy-mm-dd): ");
                    String exp = sc.nextLine();

                    Retail product = new Retail(0, name, quantity, Date.valueOf(mfg), Date.valueOf(exp));
                    dao.addProduct(product);
                    System.out.println("Product added.");
                    break;

                case 2:
                    System.out.print("Enter product ID to update: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter new quantity: ");
                    int newQty = sc.nextInt();
                    dao.updateProductQuantity(updateId, newQty);
                    System.out.println("Product updated.");
                    break;

                case 3:
                    System.out.print("Enter product ID to remove: ");
                    int removeId = sc.nextInt();
                    dao.removeProduct(removeId);
                    System.out.println("Product removed.");
                    break;

                case 4:
                    List<Retail> products = dao.getAllProducts();
                    System.out.println("\nID\tName\t\tQuantity\tMfg Date\tExp Date");
                    System.out.println("--------------------------------------------------------------------");
                    for (Retail p : products) {
                        System.out.println(p.getProd_id() + "\t" + p.getProd_name() + "\t\t" + p.getProd_quantity() + "\t\t" + p.getManf_date() + "\t" + p.getExp_date());
                    }
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}