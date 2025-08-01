import java.time.LocalDate;

public abstract class Human {
    private String name;
    private String gender;
    private LocalDate DateOfBirth;

    public Human(String name, String gender, LocalDate dateOfBirth) {
        this.name = name;
        this.gender = gender;
        DateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }

    public abstract void DisplayInformation();
}
