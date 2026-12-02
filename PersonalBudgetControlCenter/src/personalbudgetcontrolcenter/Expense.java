package personalbudgetcontrolcenter;

import java.time.LocalDate;

public class Expense extends Transaction {

 public Expense(double amount, String category,
                LocalDate date, String description) {

     super(amount, category, date, description);
 }

 @Override
 public String getType() {
     return "EXPENSE";
 }
}

