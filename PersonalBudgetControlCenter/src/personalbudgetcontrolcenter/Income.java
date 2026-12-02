package personalbudgetcontrolcenter;

import java.time.LocalDate;

public class Income extends Transaction {

 public Income(double amount, String category,
               LocalDate date, String description) {

     super(amount, category, date, description);
 }

 @Override
 public String getType() {
     return "INCOME";
 }
}
