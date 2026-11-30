package pl.edu.zut.kj46554;

public class Person {
    private String firstName;
    private String familyName;

    public Person(){}

    public Person(String firstName, String familyName) {
        this.firstName = firstName;
        this.familyName = familyName;
    }
    // Gettery
    public String getFirstName() {
        return firstName;
    }

    public String getFamilyName() {
        return familyName;
    }
    // Settery
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

}
