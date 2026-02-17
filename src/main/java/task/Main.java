package task;

import com.github.javafaker.*;
import com.github.javafaker.Number;
import lessonProject.FieldType;
import lessonProject.Pairs;
import lessonProject.Request;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;



public class Main {
    public static void main(String[] args) throws IOException {
        Faker faker = new Faker();
        PhoneNumber phoneNumber = faker.phoneNumber();
        Name name = faker.name();
        Number number = faker.number();
        Country country = faker.country();

        Map<FieldType, Supplier<Object>> functions = new HashMap<>();
        functions.put(FieldType.FULL_NAME, () -> name.fullName());
        functions.put(FieldType.USERNAME, () -> name.username());
        functions.put(FieldType.AGE, () -> number.numberBetween(1, 100));
        functions.put(FieldType.TITLE, () -> name.title());
        functions.put(FieldType.COUNTRY, () -> country.name());
        functions.put(FieldType.PHONE_NUMBER, () -> phoneNumber.cellPhone());
        Request request = getRequest();
        StringBuilder sqlData = new StringBuilder();
        String tableName = "users";
        for (int i = 0; i < request.getCount(); i++) {
            sqlData.append("INSERT INTO ").append(tableName).append(" (full_name, age, title, country) VALUES (")
                    .append("'").append(faker.name().fullName()).append("', ")
                    .append(faker.number().numberBetween(18, 65)).append(", ")
                    .append("'").append(faker.name().title()).append("', ")
                    .append("'").append(faker.address().country()).append("'),")
                    .append("'").append(faker.phoneNumber().phoneNumber()).append("');\n");
        }
        Files.writeString(Path.of("data.sql"),sqlData.toString());
    }

    private static Request getRequest() {
        Request request = new Request("data.sql", 10, "sql",
                List.of(
                        new Pairs("full_name", FieldType.FULL_NAME),
                        new Pairs("user_name", FieldType.USERNAME),
                        new Pairs("age", FieldType.AGE),
                        new Pairs("title", FieldType.TITLE),
                        new Pairs("country", FieldType.COUNTRY),
                        new Pairs("phone_number", FieldType.PHONE_NUMBER)
                ));
        List<Pairs> pairs = request.getPairs();
        return request;
    }
}