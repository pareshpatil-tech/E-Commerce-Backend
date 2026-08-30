import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ecommercebackendmenusystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        userDAO udao = new userDAO();
        ProductDAO pdao = new ProductDAO();
        CartDAO cdao = new CartDAO();
        orderDAO odao = new orderDAO();

        System.out.println("=====E-Commerce Backend=====");
        System.out.println("1. User Details");
        System.out.println("2. Product Details");
        System.out.println("3. Cart Details ");
        System.out.println("4. Order Details ");
        System.out.println("5. Exit ");

        System.out.println("Enter the Choice: ");
        int choice = sc.nextInt();

        while (true) {
            if (choice == 1) {
                System.out.println("===User Details===");
                System.out.println("1. Add User ");
                System.out.println("2. View All User");
                System.out.println("3. Search User ");
                System.out.println("4. Update User ");
                System.out.println("5. Delete User ");
                System.out.println("6. Exit ");

                System.out.println("Enter your Choice: ");
                int choice1 = sc.nextInt();

                if (choice1 == 1) {
                    sc.nextLine();
                    System.out.println("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter your gender: ");
                    String gender = sc.nextLine();
                    System.out.println("Enter your Email: ");
                    String email = sc.nextLine();
                    udao.addUser(new user(name, gender, email));
                    System.out.println("User Added Sucessfully");
                    break;
                }

                else if (choice1 == 2) {
                    List<user> list = udao.getalluserss();
                    if (list.isEmpty()) {
                        System.out.println("No Student Found");
                        break;
                    } else {
                        for (user u : list) {
                            System.out.println(u);
                        }

                        return;
                    }
                }

                else if (choice1 == 3) {
                    System.out.println("Enter your id: ");
                    int id = sc.nextInt();
                    user found = udao.getsearchbyid(id);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("User Not Found");
                    }
                    break;
                }

                else if (choice1 == 4) {
                    System.out.println("====UPDATE USER====");
                    sc.nextLine();

                    System.out.println("Enter your ID: ");
                    int user_id = sc.nextInt();

                    user existinguser = udao.getsearchbyid(user_id);
                    if (existinguser != null) {
                        sc.nextLine();

                        System.out.println("Enter your name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter your email: ");
                        String email = sc.nextLine();

                        udao.updateuser(new user(name, name, email), user_id);
                        System.out.println("User Data Update");
                        break;

                    }

                    else if (choice1 == 5) {
                        System.out.println("Enter your ID: ");
                        int id = sc.nextInt();
                        udao.deleteuser(id);
                        System.out.println("User Data Deleted");
                        break;
                    }

                    else if (choice1 == 6) {
                        System.out.println("Program Ended");
                        break;
                    }

                    else {
                        System.out.println("Invalid Choice");
                    }

                } else if (choice == 2) {

                    System.out.println("===Product Details====");
                    System.out.println("1. ADD Product");
                    System.out.println("2. View Product");
                    System.out.println("3. Search product");
                    System.out.println("4. Update Product");
                    System.out.println("5. Delete Product");
                    System.out.println("6. Exit");
                    System.out.println("Enter your choice: ");
                    int choice2 = sc.nextInt();

                    while (true) {

                        if (choice2 == 1) {
                            System.out.println("====Add Product====");
                            sc.nextLine();

                            System.out.println("ENter product name: ");
                            String name = sc.nextLine();

                            System.out.println("Enter product price: ");
                            int price = sc.nextInt();

                            System.out.println("Enter Quantity: ");
                            int quantity = sc.nextInt();

                            pdao.addProduct(new product(name, price, quantity));
                            System.out.println("Product Added Sucessfully");
                            break;

                        } else if (choice2 == 2) {
                            System.out.println("====VIEW PRODUCT====");
                            List<product> list = pdao.getallproducts();
                            if (list.isEmpty()) {
                                System.out.println("No Products Found");
                                break;
                            } else {
                                for (product p : list) {
                                    System.out.println(p);
                                }
                            }
                            break;
                        }

                        else if (choice2 == 3) {
                            System.out.println("====Search Product====");
                            System.out.println("Enter product ID: ");
                            int id = sc.nextInt();
                            product found = pdao.searchbyid(id);
                            if (found != null) {
                                System.out.println(found);
                            } else {
                                System.out.println("Product Not Found");
                            }
                            break;
                        }

                        else if (choice2 == 4) {
                            System.out.println("====Update Product====");
                            sc.nextLine();

                            System.out.println("Enter product ID: ");
                            int product_id = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Enter product name: ");
                            String product_name = sc.nextLine();

                            System.out.println("Enter product price: ");
                            int product_price = sc.nextInt();

                            System.out.println("Enter Quantity: ");
                            int quantity = sc.nextInt();

                            pdao.updateProduct(new product(product_name, product_price, quantity), product_id);
                            System.out.println("Product Updated Sucessfully");
                            break;
                        }

                        else if (choice2 == 5) {
                            System.out.println("====Delete Product====");
                            System.out.println("Enter your ID: ");
                            int cart_id = sc.nextInt();
                            pdao.deleteproduct(cart_id);
                            System.out.println("Product Deleted Sucessfully");
                            break;
                        }

                        else if (choice2 == 6) {
                            System.out.println("Program Ended");
                            break;
                        }

                        else {
                            System.out.println("Invalid Poduct");
                        }
                    }

                } else if (choice == 3) {
                    System.out.println("====CART DETAILS====");
                    System.out.println("1. ADD CART ");
                    System.out.println("2. VIEW CART");
                    System.out.println("3. SEARCH CART");
                    System.out.println("4. UPDATE CART");
                    System.out.println("5. DELETE CART");
                    System.out.println("6. EXIT");
                    System.out.println("Enter your choice: ");
                    int choice3 = sc.nextInt();

                    while (true) {
                        if (choice3 == 1) {
                            System.out.println("====ADD CART====");
                            sc.nextLine();

                            System.out.println("Enter your id: ");
                            int user_id = sc.nextInt();

                            System.out.println("Enter Product ID: ");
                            int product_id = sc.nextInt();

                            System.out.println("Enter Product Quantity: ");
                            int quantity = sc.nextInt();

                            cdao.addCart(new cart(user_id, product_id, quantity));
                            System.out.println("Cart Added Sucessfully");
                            break;
                        }

                        if (choice3 == 2) {
                            System.out.println("====VIEW CART====");
                            List<cart> list = cdao.getallcart();
                            if (list.isEmpty()) {
                                System.out.println("No Cart available");
                            } else {
                                for (cart c : list) {
                                    System.out.println(c);
                                }
                            }
                            break;
                        } else {
                            if (choice3 == 3) {
                                System.out.println("====SEARCH CART====");
                                System.out.println("Enter your cart ID: ");
                                int cart_id = sc.nextInt();
                                cart found = cdao.searchbyid(cart_id);
                                if (found != null) {
                                    System.out.println(found);
                                } else {
                                    System.out.println("Cart Not Found");
                                }
                                break;
                            }

                            if (choice3 == 4) {
                                System.out.println("====UPDATE CART====");
                                sc.nextLine();

                                System.out.println("Enter your cart ID: ");
                                int cart_id = sc.nextInt();

                                System.out.println("Enter your product ID: ");
                                int product_id = sc.nextInt();

                                System.out.println("Enter product quantity: ");
                                int quantity = sc.nextInt();

                                cdao.updatecart(new cart(cart_id, product_id, quantity), cart_id);
                                System.out.println("Cart Updated Sucessfully");
                                break;
                            }

                            if (choice3 == 5) {
                                System.out.println("====DELETE CART====");
                                System.out.println("Enter your id: ");
                                int id = sc.nextInt();
                                cdao.deletebyid(id);
                                System.out.println("Cart Deleted Succesfully");
                                break;
                            }

                            if (choice3 == 6) {
                                System.out.println("Program Ended");
                                break;
                            }

                            System.out.println("Invalid Choice");
                        }
                    }
                } else if (choice == 4) {
                    System.out.println("====Order Details====");
                    System.out.println("1. ADD Order");
                    System.out.println("2. View All Orders ");
                    System.out.println("3. Update Order ");
                    System.out.println("4. Delete Order ");
                    System.out.println("5. Exit ");
                    System.out.println("Enter your choice: ");
                    int choice4 = sc.nextInt();

                    while (true) {
                        if (choice4 == 1) {
                            System.out.println("Enter your ID: ");
                            int id = sc.nextInt();
                            System.out.println("Enter your Product ID: ");
                            int product_id = sc.nextInt();
                            System.out.println("Enter quantity: ");
                            int quantity = sc.nextInt();
                            System.out.println("Enter total price: ");
                            int price = sc.nextInt();
                            LocalDate order_date = LocalDate.now();
                            odao.addCart(new orders(id, product_id, quantity, price, order_date));
                            System.out.println("Order Add Succesfully");
                            break;
                        }

                        else if (choice4 == 2) {
                            System.out.println("====view all orders====");
                            List<orders> list = odao.getallOrders();
                            if (list.isEmpty()) {
                                System.out.println("No Cart available");
                            } else {
                                for (orders o : list) {
                                    System.out.println(o);
                                }
                            }
                            break;
                        }

                        else if (choice4 == 3) {
                            System.out.println("====Update Order====");
                            sc.nextLine();

                            System.out.println("Enter order ID: ");
                            int order_id = sc.nextInt();

                            System.out.println("Enter your ID: ");
                            int user_id = sc.nextInt();

                            System.out.println("Enter product ID: ");
                            int product_id = sc.nextInt();

                            System.out.println("Enter Quantity: ");
                            int quantity = sc.nextInt();

                            System.out.println("Enter total price: ");
                            int price = sc.nextInt();

                            LocalDate order_date = LocalDate.now();

                            odao.updateOrders(new orders(user_id, product_id, quantity, price, order_date), order_id);
                            System.out.println("order update sucessfully");
                            break;
                        }

                        else if (choice4 == 4) {
                            System.out.println("====DELETE ORDER====");
                            System.out.println("Enter your ID: ");
                            int id = sc.nextInt();
                            odao.deleteOrders(id);
                            System.out.println("order deleted sucessfully");
                            break;
                        }

                        else if (choice4 == 5) {
                            System.out.println("Program Ended");
                            break;
                        }

                        else {
                            System.out.println("Invalid choice");

                        }

                    }
                }

            }
            sc.close();

        }

    }
}
