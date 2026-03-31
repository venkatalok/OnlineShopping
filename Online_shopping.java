package p1;
import java.util.*;

class Product {
    int id;
    String name;
    int price;

    Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Cart {
    class Node {
        Product data;
        Node next;

        Node(Product p) {
            data = p;
            next = null;
        }
    }

    Node head = null;

    void add(Product p) {
        try {
            Node n = new Node(p);
            n.next = head;
            head = n;
            System.out.println("Added to cart");
        } catch (Exception e) {
            System.out.println("Error adding to cart: " + e.getMessage());
        }
    }

    void removeLast() {
        try {
            if (head == null) {
                System.out.println("Cart empty");
                return;
            }
            head = head.next;
            System.out.println("Last item removed");
        } catch (Exception e) {
            System.out.println("Error removing item: " + e.getMessage());
        }
    }

    void display() {
        try {
            Node temp = head;
            int total = 0;

            if (temp == null) {
                System.out.println("Cart empty");
                return;
            }

            System.out.println("\nCart Items:");
            while (temp != null) {
                System.out.println(temp.data.id + " " + temp.data.name + " ₹" + temp.data.price);
                total += temp.data.price;
                temp = temp.next;
            }

            System.out.println("Total = ₹" + total);
        } catch (Exception e) {
            System.out.println("Error displaying cart: " + e.getMessage());
        }
    }
}

class MyStack {
    int top = -1;
    String[] s = new String[10];

    boolean isEmpty() {
        return top == -1;
    }

    void push(String x) {
        try {
            if (top == s.length - 1) {
                System.out.println("Stack Overflow");
                return;
            }
            s[++top] = x;
        } catch (Exception e) {
            System.out.println("Error pushing to stack: " + e.getMessage());
        }
    }

    String pop() {
        try {
            if (isEmpty()) {
                return null;
            }
            return s[top--];
        } catch (Exception e) {
            System.out.println("Error popping from stack: " + e.getMessage());
            return null;
        }
    }
}

class MyQueue {
    int front = -1, rear = -1;
    String[] q = new String[10];

    boolean isEmpty() {
        return front == -1;
    }

    void add(String x) {
        try {
            if (rear == q.length - 1) {
                System.out.println("Queue full");
                return;
            }
            if (front == -1) front = 0;
            q[++rear] = x;
        } catch (Exception e) {
            System.out.println("Error adding to queue: " + e.getMessage());
        }
    }

    String poll() {
        try {
            if (isEmpty()) return null;

            String val = q[front];

            if (front == rear)
                front = rear = -1;
            else
                front++;

            return val;
        } catch (Exception e) {
            System.out.println("Error polling queue: " + e.getMessage());
            return null;
        }
    }
}

public class Online_shopping {

    static Product[] products = new Product[5];

    static void init() {
        try {
            products[0] = new Product(1, "Laptop", 50000);
            products[1] = new Product(2, "Phone", 20000);
            products[2] = new Product(3, "Shoes", 3000);
            products[3] = new Product(4, "Watch", 2000);
            products[4] = new Product(5, "Bag", 1500);
        } catch (Exception e) {
            System.out.println("Error initializing products: " + e.getMessage());
        }
    }

    static void showProducts() {
        try {
            System.out.println("\nAvailable Products:");
            for (int i = 0; i < products.length; i++) {
                System.out.println(products[i].id + " " +
                        products[i].name + " ₹" +
                        products[i].price);
            }
        } catch (Exception e) {
            System.out.println("Error showing products: " + e.getMessage());
        }
    }

    static Product search(int id) {
        try {
            for (int i = 0; i < products.length; i++) {
                if (products[i].id == id)
                    return products[i];
            }
        } catch (Exception e) {
            System.out.println("Error searching product: " + e.getMessage());
        }
        return null;
    }

    static void sort() {
        try {
            for (int i = 0; i < products.length - 1; i++) {
                for (int j = 0; j < products.length - i - 1; j++) {
                    if (products[j].price > products[j + 1].price) {
                        Product temp = products[j];
                        products[j] = products[j + 1];
                        products[j + 1] = temp;
                    }
                }
            }

            System.out.println("\nProducts sorted by price:");
            showProducts();
        } catch (Exception e) {
            System.out.println("Error sorting products: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();
        MyStack stack = new MyStack();
        MyQueue queue = new MyQueue();

        init();

        int ch;

        do {
            try {
                System.out.println("\n1.View Items 2.Add to Cart 3.View Cart 4.Sort 5.Undo 6.Order 7.Process 0.Exit");
                System.out.print("Enter choice: ");
                ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        showProducts();
                        break;

                    case 2:
                        showProducts();
                        System.out.print("Enter id: ");
                        int id = sc.nextInt();

                        Product p = search(id);

                        if (p != null) {
                            cart.add(p);
                            stack.push("Added " + p.name);
                        } else {
                            System.out.println("Product not found");
                        }
                        break;

                    case 3:
                        cart.display();
                        break;

                    case 4:
                        sort();
                        break;

                    case 5:
                        String action = stack.pop();
                        if (action != null) {
                            cart.removeLast();
                            System.out.println("Undo: " + action);
                        } else {
                            System.out.println("Nothing to undo");
                        }
                        break;

                    case 6:
                        queue.add("Order placed successfully");
                        System.out.println("Order added");
                        break;

                    case 7:
                        String order = queue.poll();
                        if (order != null) {
                            System.out.println("Processing: " + order);
                        } else {
                            System.out.println("No orders");
                        }
                        break;

                    case 0:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine(); 
                ch = -1;
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                ch = -1;
            }

        } while (ch != 0);

        sc.close();
    }
}