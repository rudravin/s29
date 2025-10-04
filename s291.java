import java.util.Scanner;
class Customer {
    int custNo;
    String custName;
    String contact;
    String custAddr;

    Customer(int no, String name, String contact, String addr) {
        this.custNo = no;
        this.custName = name;
        this.contact = contact;
        this.custAddr = addr;
    }

    void display() {
        System.out.println("Customer No: " + custNo);
        System.out.println("Customer Name: " + custName);
        System.out.println("Contact Number: " + contact);
        System.out.println("Address: " + custAddr);
    }
}

public class s291{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Customer[] customers = new Customer[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of customer " + (i+1));
            System.out.print("Customer No: "); int no = sc.nextInt(); sc.nextLine();
            System.out.print("Name: "); String name = sc.nextLine();
            System.out.print("Contact Number: "); String contact = sc.nextLine();
            System.out.print("Address: "); String addr = sc.nextLine();

            customers[i] = new Customer(no, name, contact, addr);
        }
        System.out.print("\nEnter contact number to search: ");
        String searchContact = sc.nextLine();

        boolean found = false;
        for (Customer c : customers) {
            if (c.contact.equals(searchContact)) {
                System.out.println("\nCustomer Found:");
                c.display();
                found = true;
                break;
            }
        }

        if (!found) System.out.println("Customer with contact number " + searchContact + " not found.");

        sc.close();
    }
}
