package lab2.ex2;

public class PersonalDataAdapter implements PersonalInformation {

    private final PersonalDataI adaptee;
    public PersonalDataAdapter(PersonalDataI adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public String getPersonalInformation() {
        String name = adaptee.getName();
        int yearOfBirth = adaptee.getBDay().getYear(); // Data transformation
        String email = adaptee.getEmail();
        String telephone = adaptee.getTelephone();

        return String.format(
                "{\"name\":\"%s\",\"year of birth\":%d,\"email\":\"%s\",\"telephone\":\"%s\"}",
                name, yearOfBirth, email, telephone
        );
    }
}
