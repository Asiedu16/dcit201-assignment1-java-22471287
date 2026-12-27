// Justina Asiedu

// 22471287

// q1-encapsulation

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = (double)5000.0F;

    public MoMoWallet(String var1, String var2, String var3) {
        if (var2 != null && var2.matches("0\\d{9}")) {
            if (var3 != null && var3.matches("\\d{4}")) {
                this.ownerName = var1;
                this.phoneNumber = var2;
                this.pin = var3;
                this.balance = (double)0.0F;
                this.withdrawnToday = (double)0.0F;
                this.transactionCount = 0;
            } else {
                throw new IllegalArgumentException("PIN must be exactly 4 digits.");
            }
        } else {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0.");
        }
    }

    public boolean deposit(double var1) {
        if (var1 <= (double)0.0F) {
            return false;
        } else {
            this.balance += var1;
            ++this.transactionCount;
            return true;
        }
    }

    public boolean withdraw(double var1, String var3) {
        if (!this.pin.equals(var3)) {
            return false;
        } else if (var1 <= (double)0.0F) {
            return false;
        } else if (var1 > this.balance) {
            return false;
        } else if (this.withdrawnToday + var1 > (double)5000.0F) {
            return false;
        } else {
            this.balance -= var1;
            this.withdrawnToday += var1;
            ++this.transactionCount;
            return true;
        }
    }

    public boolean transfer(MoMoWallet var1, double var2, String var4) {
        if (var1 == null) {
            return false;
        } else if (var1 == this) {
            return false;
        } else if (!this.withdraw(var2, var4)) {
            return false;
        } else if (!var1.deposit(var2)) {
            this.balance += var2;
            this.withdrawnToday -= var2;
            --this.transactionCount;
            return false;
        } else {
            return true;
        }
    }

    public boolean changePin(String var1, String var2) {
        if (!this.pin.equals(var1)) {
            return false;
        } else if (var2 != null && var2.matches("\\d{4}")) {
            this.pin = var2;
            return true;
        } else {
            return false;
        }
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public int getTransactionCount() {
        return this.transactionCount;
    }

    public String getMaskedphone() {
        String var10000 = this.phoneNumber.substring(0, 3);
        return var10000 + "****" + this.phoneNumber.substring(7);
    }

    public String toString() {
        String var10000 = this.ownerName;
        return var10000 + "(" + this.getMaskedphone() + "):GHS" + String.format("%.2f", this.balance);
    }
}
