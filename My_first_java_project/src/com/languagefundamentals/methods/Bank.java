package com.languagefundamentals.methods;

//simple Banking Application
public class Bank {

	static int currentBalance = 1000;

	public static void greetcustomer() {
		System.out.println("Hi, welcome to the banking application");
	}

	public void deposit(int amount) {
		currentBalance = currentBalance + amount;
		System.out.println("Amount is deposited successfully ");

	}

	public static void withdrawal(int amount) {
		currentBalance = currentBalance - amount;
		System.out.println("Amount is withdrawn successfully");

	}

	public int getcurrentbalance() {
		return currentBalance;
	}

	public static void main(String[] args) {
		greetcustomer();
		Bank bank = new Bank();
		System.out.println("Current balance is : " + bank.getcurrentbalance());
		bank.deposit(500);
		System.out.println("Current balance is : " + bank.getcurrentbalance());
		withdrawal(300);
		System.out.println("Current balance is : " + bank.getcurrentbalance());

	}
}

/// Explaination
/*
This Java program is a simple Banking Application. It demonstrates important Java concepts such as:
1. Static variables
2. Static methods
3. Non-static methods
4. Objects
5. Methods with parameters
6. Return statements
Let's understand it step by step.
1. Package declaration
package com.languagefundamentals;


- package is a keyword.
- It is used to group related Java classes.
- Here, Bank class belongs to the com.languagefundamentals package.
2. Class declaration
public class Bank {


- public means the class can be accessed from other packages.
- class is used to create a class.
- Bank is the class name.
3. Static variable
static int currentBalance = 1000;


- static means the variable belongs to the class.
- int is the data type.
- currentBalance is the variable name.
- 1000 is the initial balance.
Important: A static variable is shared by all objects of the class.

For example, if one object deposits ₹500, the balance becomes ₹1500. Other objects also see the updated balance.
4. Static method – greetcustomer()
public static void greetcustomer() {
    System.out.println("Hi, welcome to the banking application");
}


This method displays a welcome message.
- public – accessible from anywhere (subject to class access).
- static – belongs to the class.
- void – does not return any value.
- greetcustomer() – method name.
Why is it static?

Because we can call it directly using the class name without creating an object.
Bank.greetcustomer();


In your program, you call it directly because you are already inside the same class:
greetcustomer();


5. Non-static method – deposit()
public void deposit(int amount) {
    currentBalance = currentBalance + amount;

    System.out.println("Amount is deposited successfully");
}


This method is used to deposit money.

Let's understand:
- public – accessible from other classes.
- void – does not return a value.
- deposit() – method name.
- int amount – parameter that receives the deposit amount.
Example:
bank.deposit(500);


Here:
- 500 is the argument.
- amount receives the value 500.
Calculation:
currentBalance = 1000 + 500;


New balance = ₹1500.

Why is it non-static?

Because it is an instance method. We call it using an object:
bank.deposit(500);


6. Static method – withdrawal()
public static void withdrawal(int amount) {
    currentBalance = currentBalance - amount;

    System.out.println("Amount is withdrawn successfully");
}


This method is used to withdraw money.

Example:
withdrawal(300);


Calculation:
currentBalance = 1500 - 300;


New balance = ₹1200.

Why is it static?

Because we can call it directly without creating an object.

You can also call it using:
Bank.withdrawal(300);


7. Non-static method – getcurrentbalance()
public int getcurrentbalance() {
    return currentBalance;
}


This method returns the current bank balance.
- public – accessible from other classes.
- int – return type.
- getcurrentbalance() – method name.
- return – sends the current balance back to the calling method.
Example:
System.out.println(bank.getcurrentbalance());


It returns 1200 and prints it.

Remember:
- void → Does not return a value.
- int → Returns an integer value.
- return → Sends a value back to the caller.
8. Main method
public static void main(String[] args) {


This is the starting point of Java program execution.

Let's understand each statement.

Step 1: Call the welcome method
greetcustomer();


Output:
Hi, welcome to the banking application


Step 2: Create an object
Bank bank = new Bank();


Here:
- Bank – class name.
- bank – reference variable.
- new – creates an object.
- Bank() – constructor.
Step 3: Display initial balance
System.out.println("Current balance is : " + bank.getcurrentbalance());


The method returns 1000.

Output:
Current balance is : 1000


Step 4: Deposit money
bank.deposit(500);


Adds ₹500 to the existing balance.

New balance = ₹1500.

Step 5: Display updated balance
System.out.println("Current balance is : " + bank.getcurrentbalance());


Output:
Current balance is : 1500


Step 6: Call getcurrentbalance()
bank.getcurrentbalance();


This method returns the balance, but you are not printing or storing the returned value.

Therefore, nothing will be displayed.

Step 7: Withdraw money
withdrawal(300);


Subtracts ₹300 from the current balance.

New balance = ₹1200.

Step 8: Display final balance
System.out.println("Current balance is : " + bank.getcurrentbalance());


Output:
Current balance is : 1200



9. Complete program output
Console Output

Hi, welcome to the banking application
Current balance is : 1000
Amount is deposited successfully
Current balance is : 1500
Amount is withdrawn successfully
Current balance is : 1200



10. Difference between static and non-static in your program
Static	Non-static
currentBalance	—
greetcustomer()	deposit()
withdrawal()	getcurrentbalance()
Belongs to the class	Belongs to an object
Can be called directly	Called using an object

One important point: Although currentBalance is static, both static and non-static methods can access it because it belongs to the class.
11. Understand the balance changes
Initial balance
₹1,000


+ Deposit ₹500

₹1,500

− Withdrawal ₹300

₹1,200


Final balance
₹1,200


One real-world improvement: Your current program allows withdrawing more money than the available balance. 
In a real banking application, you should check whether sufficient balance is available before withdrawing.

*/

/// why we use Return

/// Real-life example Imagine you ask a bank employee, "What is my balance?"
/// - You ask → Method call.
/// - Employee checks → Method executes.
/// - Employee tells you ₹1000 → return 1000.
/// - You receive the answer → Returned value. Remember these three things
/// - print → Shows the value on the screen.
/// - return → Sends the value back.

/// - void → Method does not return a value. In one sentence: return is used when
///   we want a method to give its result back so we can use that result
///   somewhere else.

/*
First, understand the meaning of return, then we will see how all your banking methods work together.
1. What does return mean in Java?
Look at your code:
public int getcurrentbalance() {
    return currentBalance;
}


Imagine you go to a bank and ask:

You: What is my current balance?

Bank employee: Your balance is ₹1000.

Here, the bank employee gives you the balance. Similarly, in Java, return gives a value back to the place where the method was called.
Let's understand with Java code
public int getcurrentbalance() {
    return currentBalance;
}


Suppose:
currentBalance = 1000;


When Java executes:
bank.getcurrentbalance();


What happens?
1. Java enters the getcurrentbalance() method.
2. It finds return currentBalance;.
3. The current balance is 1000.
4. It sends 1000 back to the calling statement.
So, the method gives back the value 1000.

Remember this:
- return = Give a value back.
- int = The method returns an integer value.
- void = The method does not return a value.
2. Difference between return and print
This is very important.

Consider these two methods:

Method 1: Using print
public void getBalance() {
    System.out.println(1000);
}


Output:
1000


This method only displays the value on the console.

Method 2: Using return
public int getBalance() {
    return 1000;
}


This method sends the value back to the caller. It does not display anything by itself.

To display the returned value:
System.out.println(getBalance());


Output:
1000


Print	Return
Displays a value	Sends a value back
Used for output	Used to give back a result
Does not give a result to the caller	Gives a result to the caller

3. Now understand all your Bank methods
Your program has five methods.

Let's understand what each method does.
Method 1: greetcustomer()
public static void greetcustomer() {
    System.out.println("Hi, welcome to the banking application");
}


Purpose: Display a welcome message.

When you call:
greetcustomer();


Java enters this method and executes:
System.out.println("Hi, welcome to the banking application");


Output:
Hi, welcome to the banking application


Here, void means this method does not return anything.
Method 2: deposit()
public void deposit(int amount) {
    currentBalance = currentBalance + amount;

    System.out.println("Amount is deposited successfully");
}


Purpose: Add money to the bank balance.

Suppose you call:
bank.deposit(500);


What happens?
Step 1: Method receives the amount
deposit(500);


amount
500


Step 2: Performs calculation
currentBalance = currentBalance + amount;


1000 + 500 = 1500



Step 3: Displays message
Amount is deposited successfully


New balance: ₹1500

Notice that this method uses void. It changes the balance and displays a message, but does not return a value.
Method 3: withdrawal()
public static void withdrawal(int amount) {
    currentBalance = currentBalance - amount;

    System.out.println("Amount is withdrawn successfully");
}


Purpose: Subtract money from the bank balance.

You call:
withdrawal(300);


What happens?
1. The method receives 300.
2. It subtracts 300 from the current balance.
3. It displays a success message.
Calculation:
1500 - 300 = 1200


New balance = ₹1200.

Again, void means it does not return any value.
Method 4: getcurrentbalance()
public int getcurrentbalance() {
    return currentBalance;
}


Purpose: Get the current bank balance.

Suppose the balance is ₹1200.

When you call:
bank.getcurrentbalance();


The method sends 1200 back to the calling statement.

For example:
int balance = bank.getcurrentbalance();


Now:
balance = 1200


You can also print it:
System.out.println(bank.getcurrentbalance());


Output:
1200


Why do we use int instead of void here?

Because we want this method to give the balance back to the caller.
4. How all methods work together in main()
Now let's understand the complete execution order.

Your main method:
public static void main(String[] args) {

    greetcustomer();

    Bank bank = new Bank();

    System.out.println("Current balance is : " + bank.getcurrentbalance());

    bank.deposit(500);

    System.out.println("Current balance is : " + bank.getcurrentbalance());

    bank.getcurrentbalance();

    withdrawal(300);

    System.out.println("Current balance is : " + bank.getcurrentbalance());

}


Java executes these statements one by one, from top to bottom.
Program execution flow
1. Call greetcustomer()
   
   Displays welcome message.
   Welcome message printed
2. Create Bank object
   Bank bank = new Bank();
   
   
   Creates an object of Bank class.
3. Call getcurrentbalance()
   bank.getcurrentbalance()
   
   
   Returns 1000.
   Balance: ₹1000
4. Call deposit(500)
   
   Adds 500 to the existing balance.
   Balance: ₹1500
5. Call getcurrentbalance() again
   
   Returns the updated balance, 1500.
   Balance: ₹1500
6. Call getcurrentbalance() alone
   bank.getcurrentbalance();
   
   
   Returns 1500, but you neither print nor store it. So nothing appears.
7. Call withdrawal(300)
   
   Subtracts 300 from 1500.
   Balance: ₹1200
8. Call getcurrentbalance() for the last time
   
   Returns 1200 and prints it.
   Final balance: ₹1200

5. One important concept: How does one method call another method?
For example:
System.out.println(bank.getcurrentbalance());


There are actually two operations happening here.

First:
bank.getcurrentbalance()


This calls the method and receives the returned value 1000.

Second:
System.out.println(1000);


This displays the returned value.

Think of it like this:
getcurrentbalance()

Method executes

return currentBalance
₹1000
Sends the value back

System.out.println(1000)

Displays the value


6. Test your understanding
1. What does return do in Java?

Displays a value

Sends a value back to the caller

Creates an object

Correct!

return sends the method's result back to the place where the method was called.



2. What happens when we call bank.getcurrentbalance() alone?

It prints the balance

It returns the balance, but nothing is displayed

It deletes the balance

Correct!

The method returns the value, but without print or storage, you won't see it.



3. Why do we use int in getcurrentbalance()?

Because it returns an integer

Because it prints a message

Because it creates an object

Correct!

int specifies that the method returns an integer value.


Submit answersYour score: 3/3

The most important thing to remember:
- deposit() → Adds money.
- withdrawal() → Subtracts money.
- greetcustomer() → Displays a welcome message.
- getcurrentbalance() → Gives the current balance back using return.
Once you understand the difference between void, int, print and return, you will understand a major part of Java methods.

*/
