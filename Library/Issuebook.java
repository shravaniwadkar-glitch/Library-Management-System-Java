package Library;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Issuebook 
{
	    String bookName;
	    LocalDate issueDate;
	    LocalDate returnDate;
	    int allowedDays = 7;
	    double finePerDay = 5;

	    public Issuebook(String bookName) {
	        this.bookName = bookName;
	        issueDate = LocalDate.now();
	    }

	    public void returnBook() {

	    	returnDate = LocalDate.now();

	        long days = ChronoUnit.DAYS.between(issueDate, returnDate);

	        System.out.println("Book returned on: " + returnDate);
	        System.out.println("Total days: " + days);

	        if (days > 7) {
	            long lateDays = days - 7;
	            double fine = lateDays * 5;

	            System.out.println("Late by " + lateDays + " days.");
	            System.out.println("Fine: ₹" + fine);
	        } else {
	            System.out.println("Returned within time. No fine.");
	        }
	    }
	}

