package Daywise_Assignments;

public class Day2_Hands_on_Assignments {
    public static void main(String[] args) {

        //BASIC
        //1. Create variables for employee name, ID, department, salary and active status. Print a neat report.

        String emp_name = "Gaurav Bhandari";
        String ID = "QA1234";
        String dept = "Information Technology";
        Float sal = 100000.0f;
        String status = "Active";
        System.out.println("Employee Report");
        System.out.println("Employee Name : " + emp_name);  // Employee Name : Gaurav Bhandari
        System.out.println("ID : " + ID);                   // ID : QA1234
        System.out.println("Department : " + dept);          // Department : Information Technology
        System.out.println("Salary : " + sal);               // Salary : 100000.0
        System.out.println("Status : " + status);            // Status : Active
        System.out.println(" ");

        //2. Create a product with price and quantity. Calculate subtotal, 18% tax and final total.
        String Prd_name = "XYZ";
        Float price = 85.68f;
        int qty = 48;
        Float sub_ttl = price * qty;                    // 85.68 * 48 = 4112.64
        float tax = sub_ttl * 0.18f;                    // 4112.64 * 0.18 = 740.27527
        float total = sub_ttl + tax;                    // 4112.64 + 740.27527 = 4852.9155
        System.out.println("Sub Total = " + sub_ttl);    // 4112.64
        System.out.println("Tax = " + tax);              // 740.27527
        System.out.println("Final Total = " + total);   // 4852.9155
        System.out.println(" ");


        //3. Read an integer and print whether it is positive, negative or zero.
        int a = -780;
        int b = 80;
        int c = 0;
        System.out.println(a == 0 ? "Equal to Zero" : (a > 0 ? "Positive Integer" : "Negative Integer")); // Negative Integer
        System.out.println(b == 0 ? "Equal to Zero" : (b > 0 ? "Positive Integer" : "Negative Integer")); // Positive Integer
        System.out.println(c == 0 ? "Equal to Zero" : (c > 0 ? "Positive Integer" : "Negative Integer")); // Equal to Zero
        System.out.println(" ");

        //4. Check whether a number is divisible by both 3 and 5 using logical operators.
        int x = 10, y = 15;
        boolean div = x % 3 == 0 && x % 5 == 0;
        boolean div1 = y % 3 == 0 && y % 5 == 0;
        System.out.println(div ? "Divisible by both 3 and 5" : "Not divisible by both 3 and 5 "); // Not divisible by both 3 and 5
        System.out.println(div1 ? "Divisible by both 3 and 5" : "Not divisible by both 3 and 5 "); // Divisible by both 3 and 5
        System.out.println(" ");

        //5. Create two integers and print sum, difference, product, quotient and remainder.
        int a1 = 46, b1 = 78;
        System.out.println("Sum : " + (a1 + b1));            // 46 + 78 = 124
        System.out.println("Difference : " + (a1 - b1));     // 46 - 78 = -32
        System.out.println("Product : " + (a1 * b1));        // 46 * 78 = 3588
        System.out.println("Quotient : " + (a1 / b1));       // 46 / 78 = 0
        System.out.println("Remainder : " + (a1 % b1));      // 46 % 78 = 46
        System.out.println(" ");


        // Intermediate
        //1. Calculate simple interest using principal, rate and time.
        int principal = 4567;
        int rate = 8;
        int time = 5;
        float SI = (principal * rate * time) / 100;  // (4567 * 8 * 5)/100 = 182680/100 = 1826.00
        System.out.println("Simple Interest : " + SI); // 1826.0
        System.out.println(" ");

        //2. Write an eligibility check: age >= 18 AND income >= 25000.
        int age = 25;
        int income = 50000;
        boolean eli_chck = age >= 18 && income >= 25000;
        System.out.println(eli_chck ? "Eligible" : "Not Eligible");  // Eligible
        System.out.println(" ");

        //3. Use ternary to mark an order as &quot;Free Delivery&quot; when amount >= 999.
        int amt = 999;
        System.out.println(amt >= 999 ? "Free Delivery" : "Delivery charges");  // Free Delivery
        System.out.println(" ");

        //4. Create a static counter that increments every time an object is created.


        //5. Demonstrate pre-increment and post-increment and explain the output.
        int x1 = 78 , y1 = 90;
        System.out.println(++x1); // 1 + x = 1 + 78 = 79 , now 79 will be printed
        System.out.println(y1++); // y1 = 90 printed now 1 will be added 90 +1 =91
        System.out.println(y1); // 91
        System.out.println(" ");


        // Challenge
        //1. Build a banking withdrawal validator using balance, withdrawal amount, accountActive and pinValid.
        float bal = 80000.8f;
        int with_amt = 45000;
        String acc_sts = "Active";
        int pin = 3456;
        boolean acc = acc_sts == "Active" && pin == 3456;
        //System.out.println(acc);
        System.out.println(acc ? (bal >= with_amt ? "Valid Pin" : "Insufficient Balance") : "Invalid Pin"); //Valid Pin
        if (acc == true && bal >= with_amt) {
            System.out.println("Withdraw Amount : " + with_amt);  // 45000
            System.out.println("Current Balance : " + (bal - with_amt));  // 80000 - 45000 = 35000.0
        }
        bal = bal - with_amt;
        System.out.println(" ");

        //2. Build an e-commerce discount rule: VIP = 10%, standard = 5%, but only when cart >= 2000.
        String cat = "Standard";  // VIP or Standard
        int cart_price = 4000;
        double dis;
        System.out.print(cart_price >= 2000 && cat == "VIP" ? "10% discount applied for VIP customer" : "");
        System.out.println(cart_price >= 2000 && cat == "Standard" ? "5% discount applied for Standard customer" : "");
        if (cart_price >= 2000 && cat == "VIP"){
            dis = cart_price * 0.10;
            System.out.println("Total Price : " +cart_price);
            System.out.println("Disocunt Applied : " +dis);
            System.out.println("Final Amount : " +(cart_price - dis));
        } else if (cart_price >= 2000 && cat == "Standard") {
            dis = cart_price * 0.05;
            System.out.println("Total Price : " +cart_price);
            System.out.println("Disocunt Applied : " +dis);
            System.out.println("Final Amount : " +(cart_price - dis));
        } else
        {   System.out.println("No Discount Applied");
            System.out.println("Total Price : " +cart_price);
        }
        System.out.println(" ");


        //3. Build a flight booking rule: logged in, seats available, fare > 0, payment successful.
        String user = "AB@gmail.com";
        String pass = "AB@1234";
        int seats = 10;
        int book_seat = 1;
        int fare = 5500;
        boolean account = user == "AB@gmail.com" && pass == "AB@1234";
        System.out.println(account ? "Logged In Successfully" : "Invalid Username" +
                " or Passwaord");
        if (account == true && ((seats > 0 && fare > 0) && (seats >= book_seat && book_seat >=0))){
            System.out.println("Available Seats : " +seats);
            System.out.println("Seats Booked : " +book_seat);
            System.out.println("Total Fare : " +(book_seat * fare));
            System.out.println("Payment Successful of $" +(book_seat * fare) +".");
            seats = seats - book_seat;
            System.out.println("Remaining Seats :" + seats);

        } else if (account == true && seats < book_seat) {
            System.out.println("Required Seats Not Available");
            System.out.println("Remaining Seats :" + seats);
        }

        System.out.println(" ");



    }

}
