package beans;

import java.util.Objects;

public class Register {

    private String name;
    private String rollNumber;
    private String gender;
    private String branch;
    private String yearSemester;
    private String contactNumber;

    // Default constructor
    public Register() {
        super();
    }

    // Parameterized constructor (matches DB column order: name first, rollNumber second)
    public Register(String name, String rollNumber, String gender, String branch, String yearSemester, String contactNumber) {
        super();
        this.name = name;
        this.rollNumber = rollNumber;
        this.gender = gender;
        this.branch = branch;
        this.yearSemester = yearSemester;
        this.contactNumber = contactNumber;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getYearSemester() {
        return yearSemester;
    }

    public void setYearSemester(String yearSemester) {
        this.yearSemester = yearSemester;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    // toString() — prints name first, then rollNumber
    @Override
    public String toString() {
        return "StudentDetails [name=" + name +
               ", rollNumber=" + rollNumber +
               ", gender=" + gender +
               ", branch=" + branch +
               ", yearSemester=" + yearSemester +
               ", contactNumber=" + contactNumber + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, rollNumber, gender, branch, yearSemester, contactNumber);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Register other = (Register) obj;
        return Objects.equals(name, other.name)
                && Objects.equals(rollNumber, other.rollNumber)
                && Objects.equals(gender, other.gender)
                && Objects.equals(branch, other.branch)
                && Objects.equals(yearSemester, other.yearSemester)
                && Objects.equals(contactNumber, other.contactNumber);
    }
}
