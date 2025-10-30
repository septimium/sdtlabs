package lab2.ex2;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonalDataAdapterTest {

    @Test
    void testGetPersonalInformation() {
        PersonalDataI personalData = new PersonalData(
                "Jane Doe",
                LocalDate.of(1995, 8, 22),
                "jane.doe@example.com",
                "555-0102"
        );

        PersonalInformation adapter = new PersonalDataAdapter(personalData);

        String expectedJson = "{\"name\":\"Jane Doe\",\"year of birth\":1995,\"email\":\"jane.doe@example.com\",\"telephone\":\"555-0102\"}";

        String actualJson = adapter.getPersonalInformation();

        assertEquals(expectedJson, actualJson);
    }

}
