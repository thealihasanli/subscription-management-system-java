package Project;

public class DateInfo {
	
	private int startMonth;
    private int endMonth;
    private int startYear;
    private int endYear;
    
    // Constructor
    public DateInfo(int startMonth, int startYear) {
        this.startMonth = startMonth;
        this.endMonth = (startMonth % 12) + 1; // Assuming the subscription is for 1 year
        this.startYear = startYear;
    }


	public int getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(int startMonth) {
		this.startMonth = startMonth;
	}
	public int getEndMonth() {
		return endMonth;
	}
	public void setEndMonth(int endMonth) {
		this.endMonth = endMonth;
	}
	public int getStartYear() {
		return startYear;
	}
	public void setStartYear(int startYear) {
		this.startYear = startYear;
	}

	 public boolean includes(int month, int year) {
	        // Logic to determine if the given month and year fall within the date range
	        // Example: Assumes that startYear <= endYear and handles year boundaries
	        if (year < startYear || year > endYear) {
	            return false;
	        }
	        if (year == startYear && month < startMonth) {
	            return false;
	        }
	        if (year == endYear && month > endMonth) {
	            return false;
	        }
	        return true;
	    }
	
	public int calculateIssuesDue(int issueMonth) {
		return 0;
	}

}