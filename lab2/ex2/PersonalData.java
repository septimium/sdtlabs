package lab2.ex2;

import java.time.LocalDate;
public class PersonalData implements PersonalDataI {

    private final String name;
    private final LocalDate birthDate;
    private final String email;
    private final String telephone;

    public PersonalData(String name, LocalDate birthDate, String email, String telephone) {
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.telephone = telephone;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public LocalDate getBDay() {
        return birthDate;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getTelephone() {
        return telephone;
    }
}
