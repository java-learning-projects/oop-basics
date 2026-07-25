public class Main {
    public static void main(String[] args) {
//        Створи клас Book з полями title, author (public)
//
//        Створи обʼєкт книги і виведи дані
//        task1
//        class book{
//            String title;
//            String author;
//        }
//        book b = new book();
//        b.author = "Shewchenko";
//        b.title = "Kobzar";
////        System.out.println(b.author + " " + b.title);
//



//        task 3
//
//        class BankAccount {
//            private double balance; // інкапсуляція
//
//            public BankAccount(double initialBalance) { // конструктор
//                balance = initialBalance;
//            }
//
//
//            public double getBalance() {
//                return balance;
//            }
//
//            public void deposit(double amount) {
//                balance += amount;
//            }
//
//            public void withdraw(double amount) {
//                if (amount <= balance) {
//                    balance -= amount;
//                } else {
//                    System.out.println("Недостатньо коштів");
//                }
//            }
//        }
//
//
//
//                BankAccount account = new BankAccount(100);
//                account.deposit(50);
//                account.withdraw(30);
//                System.out.println(account.getBalance()); // 120


//        Task2

        class User {

            private String name;
            private int age;
            private String email;

            public User(String name, int age, String email) {
                this.name = name;
                this.age = age;
                this.email = email;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public int getAge() {
                return age;
            }

            public void setAge(int age) {
                this.age = age;
            }

            public String getEmail() {
                return email;
            }

            public void setEmail(String email) {
                this.email = email;
            }
        }
        User user = new User("Іван", 16, "ivan@gmail.com");

        System.out.println(user.getName());
        System.out.println(user.getAge());
        System.out.println(user.getEmail());

        user.setAge(17);
        System.out.println("Новий вік: " + user.getAge());
    }
}