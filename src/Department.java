public enum Department {

    IT("Information Technology"),
    HR("Human Resources"),
    FINANCE("Finance"),
    MARKETING("Marketing");

    private String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

// Added some code
// CODE 1
// Code 2