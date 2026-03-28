package project;
import java.util.Scanner;
public class product_searching_system {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        int[] id = new int[n];
        String[] name = new String[n];
        double[] price = new double[n];
        // INPUT PRODUCTS
        for(int i=0;i<n;i++){
            System.out.println("\nProduct "+(i+1));
            System.out.print("ID: ");
            id[i] = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            name[i] = sc.nextLine();
            System.out.print("Price: ");
            price[i] = sc.nextDouble();
        }
        int choice;
        // 🔥 LOOP ADDED HERE
        do{
            System.out.println("\n1 Search by ID");
            System.out.println("2 Search by Name");
            System.out.println("3 Search by Price Range");
            System.out.println("4 Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice==1){
                System.out.print("Enter ID: ");
                int key = sc.nextInt();
                boolean found=false;
                for(int i=0;i<n;i++){
                    if(id[i]==key){
                        System.out.println("Product Found: "+name[i]+" ₹"+price[i]);
                        found=true;
                        break;
                    }
                }
                if(!found)
                    System.out.println("Product not found");
            }
            else if(choice==2){
                System.out.print("Enter Name: ");
                String key = sc.nextLine();
                boolean found=false;
                for(int i=0;i<n;i++){
                    if(name[i].equalsIgnoreCase(key)){
                        System.out.println("Product Found: "+id[i]+" ₹"+price[i]);
                        found=true;
                        break;
                    }
                }
                if(!found)
                    System.out.println("Product not found");
            }
            else if(choice==3){
                System.out.print("Enter Minimum Price: ");
                double min = sc.nextDouble();
                System.out.print("Enter Maximum Price: ");
                double max = sc.nextDouble();
                boolean found=false;
                System.out.println("\nProducts in Range:");
                for(int i=0;i<n;i++){
                    if(price[i]>=min && price[i]<=max){
                        System.out.println(name[i]+" ₹"+price[i]);
                        found=true;
                    }
                }
                if(!found)
                    System.out.println("No products in this range");
            }
            else if(choice==4){
                System.out.println("Exiting...");
            }
            else{
                System.out.println("Invalid choice");
            }
        }while(choice!=4);   //  LOOP CONDITION
        sc.close();
    }
}