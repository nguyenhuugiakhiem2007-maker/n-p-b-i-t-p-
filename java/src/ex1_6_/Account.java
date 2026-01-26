package ex1_6_;

public class Account {

    private String id;
    private String name;
    private int balance=0;


    public Account(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance =balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
        return this.balance += amount;
    }

    public int debit(int amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
        } else {
            System.out.println("Amount exceeded balance");
        }
        return this.balance;
    }

        public int transferTo (Account another,int amount){
            if (amount <= this.balance) {
                this.balance -= amount;
                another.credit(amount);
                System.out.println("Transfer successful! " + amount + " transferred to " + another.getName());
            } else {
                System.out.println("Amount exceeded balance for transfer!");
            }
            return this.balance;
        }

        @Override
        public String toString() {
            return "Account[" + "id=" + id + ", name=" + name + ", balance=" + balance + "]";
        }

    }

