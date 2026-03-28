package project;

import java.util.*;
import java.io.*;

public class onlineshoppingsystem {

    static Scanner sc = new Scanner(System.in);

    static String productFile = "C:\\Users\\Srija Ch\\OneDrive\\fifth.txt";
    static String transactionFile = "C:\\Users\\Srija Ch\\OneDrive\\fourth.txt";

    /* ADD PRODUCT */
    static void addProductToFile(int id,String name,String category,
                                double price,int stock,double discount){

        try{
            File f = new File(productFile);
            boolean empty = !f.exists() || f.length() == 0;

            FileWriter fw = new FileWriter(f,true);

            if(empty){
                fw.write(String.format("%-5s %-15s %-15s %-10s %-10s %-10s\n",
                        "ID","Name","Category","Price","Stock","Discount"));
            }

            fw.write(String.format("%-5d %-15s %-15s %-10.2f %-10d %-10.2f\n",
                    id,name,category,price,stock,discount));

            fw.close();

        }catch(Exception e){
            System.out.println("Error saving product");
        }
    }
    /* LOAD PRODUCTS */
    static int loadProducts(int[] id,String[] name,String[] category,
                            double[] price,int[] stock,double[] discount){
        int n=0;
        try{
            File f=new File(productFile);
            if(!f.exists())
                return 0;
            Scanner fs=new Scanner(f);
            fs.nextLine(); // skip header
            while(fs.hasNextLine()){
                String line=fs.nextLine();
                // 🔥 FIX: split by multiple spaces (NOT tab)
                String data[]=line.trim().split("\\s+");
                if(data.length < 6) continue;
                id[n]=Integer.parseInt(data[0]);
                name[n]=data[1];
                category[n]=data[2];
                price[n]=Double.parseDouble(data[3]);
                stock[n]=Integer.parseInt(data[4]);
                discount[n]=Double.parseDouble(data[5]);
                n++;
            }
            fs.close();

        }catch(Exception e){
            System.out.println("Error loading products");
        }
        return n;
    }
    /* SAVE PRODUCTS */
    static void saveProducts(int n,int[] id,String[] name,String[] category,
                             double[] price,int[] stock,double[] discount){
        try{
            FileWriter fw=new FileWriter(productFile);

            fw.write(String.format("%-5s %-15s %-15s %-10s %-10s %-10s\n",
                    "ID","Name","Category","Price","Stock","Discount"));

            for(int i=0;i<n;i++){
                fw.write(String.format("%-5d %-15s %-15s %-10.2f %-10d %-10.2f\n",
                        id[i],name[i],category[i],price[i],stock[i],discount[i]));
            }
            fw.close();
        }catch(Exception e){
            System.out.println("Error saving products");
        }
    }
    /* DISPLAY */
    static void displayProducts(int n,int[] id,String[] name,String[] category,
                               double[] price,int[] stock,double[] discount){
        System.out.println("\n" +
                String.format("%-5s %-15s %-15s %-10s %-10s %-10s",
                        "ID","Name","Category","Price","Stock","Discount"));
        for(int i=0;i<n;i++){
            System.out.println(String.format("%-5d %-15s %-15s %-10.2f %-10d %-10.2f",
                    id[i],name[i],category[i],price[i],stock[i],discount[i]));
        }
    }
    /* ADD TO CART */
    static int addToCart(int n,int[] id,int[] stock,int[] cartId,int cartCount){

        System.out.print("Enter Product ID: ");
        int pid=sc.nextInt();

        for(int i=0;i<n;i++){
            if(id[i]==pid){

                if(stock[i]>0){
                    cartId[cartCount]=pid;
                    stock[i]--;
                    System.out.println("Added to cart");
                    return cartCount+1;
                }else{
                    System.out.println("Out of stock");
                    return cartCount;
                }
            }
        }
        System.out.println("Invalid ID");
        return cartCount;
    }
    /* SAVE TRANSACTION */
    static void saveTransaction(String product,double amount){
        try{
            File f=new File(transactionFile);
            boolean empty = !f.exists() || f.length() == 0;

            FileWriter fw=new FileWriter(f,true);

            if(empty){
                fw.write(String.format("%-20s %-10s\n","Product","Amount"));
            }

            fw.write(String.format("%-20s %-10.2f\n",product,amount));

            fw.close();

        }catch(Exception e){
            System.out.println("Error saving transaction");
        }
    }

    /* VIEW TRANSACTIONS */
    static void viewTransactions(){

        try{
            File f=new File(transactionFile);

            if(!f.exists()){
                System.out.println("No transactions yet");
                return;
            }

            Scanner fs=new Scanner(f);

            while(fs.hasNextLine()){
                System.out.println(fs.nextLine());
            }

            fs.close();

        }catch(Exception e){
            System.out.println("Error reading transactions");
        }
    }

    /* CHECKOUT */
    static void checkout(int cartCount,int[] cartId,
                         int n,int[] id,String[] name,
                         double[] price,double[] discount){

        double total=0;

        for(int c=0;c<cartCount;c++){
            for(int i=0;i<n;i++){

                if(cartId[c]==id[i]){

                    double finalPrice = price[i]-(price[i]*discount[i]/100);

                    total+=finalPrice;

                    System.out.println(name[i]+" = ₹"+finalPrice);

                    saveTransaction(name[i],finalPrice);
                }
            }
        }

        System.out.println("Total Bill = ₹"+total);
    }

    /* MAIN */
    public static void main(String[] args){

        int[] id=new int[100];
        String[] name=new String[100];
        String[] category=new String[100];
        double[] price=new double[100];
        int[] stock=new int[100];
        double[] discount=new double[100];

        int[] cartId=new int[100];
        int cartCount=0;

        int n=loadProducts(id,name,category,price,stock,discount);

        int choice;

        do{

            System.out.println("\nONLINE SHOP MENU");
            System.out.println("1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Add To Cart");
            System.out.println("4 Checkout");
            System.out.println("5 View Transactions");
            System.out.println("6 Exit");

            choice=sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("ID: ");
                    id[n]=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    name[n]=sc.nextLine();

                    System.out.print("Category: ");
                    category[n]=sc.nextLine();

                    System.out.print("Price: ");
                    price[n]=sc.nextDouble();

                    System.out.print("Stock: ");
                    stock[n]=sc.nextInt();

                    System.out.print("Discount: ");
                    discount[n]=sc.nextDouble();

                    addProductToFile(id[n],name[n],category[n],price[n],stock[n],discount[n]);
                    n++;
                    break;

                case 2:
                    displayProducts(n,id,name,category,price,stock,discount);
                    break;

                case 3:
                    cartCount=addToCart(n,id,stock,cartId,cartCount);
                    break;

                case 4:
                    checkout(cartCount,cartId,n,id,name,price,discount);
                    saveProducts(n,id,name,category,price,stock,discount);
                    break;

                case 5:
                    viewTransactions();
                    break;

                case 6:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        }while(choice!=6);
    }
}