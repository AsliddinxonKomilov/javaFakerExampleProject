package lessonProject;

import com.github.javafaker.*;
import com.github.javafaker.Number;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Supplier;

public class FakeDataGenerator {
    public static void main(String[] args) throws IOException {
        Faker faker = new Faker();
        PhoneNumber phoneNumber = faker.phoneNumber();
        Name name = faker.name();
        Number number = faker.number();
        Country country = faker.country();

        Map<FieldType,Supplier<Object>> functions = new HashMap<>();
        functions.put(FieldType.FULL_NAME,()-> name.fullName());
        functions.put(FieldType.USERNAME,()-> name.username());
        functions.put(FieldType.AGE,()-> number.numberBetween(1,100));
        functions.put(FieldType.TITLE,()-> name.title());
        functions.put(FieldType.COUNTRY,()-> country.name());
        functions.put(FieldType.PHONE_NUMBER,()-> phoneNumber.cellPhone());
        Request request = new Request("lessonProject/file.txt", 10, "json",
                List.of(
                        new Pairs("full_name", FieldType.FULL_NAME),
                        new Pairs("user_name", FieldType.USERNAME),
                        new Pairs("age", FieldType.AGE),
                        new Pairs("title", FieldType.TITLE),
                        new Pairs("country", FieldType.COUNTRY),
                        new Pairs("phone_number", FieldType.PHONE_NUMBER)
                ));
        List<Pairs> pairs = request.getPairs();
        StringJoiner jsonDataArray = new StringJoiner(",","[\n","\n]");
        for (int i = 0; i < request.getCount(); i++) {
            StringJoiner jsonData = new StringJoiner(",\n","{\n","\n}");
            for (Pairs pair : pairs){
                Supplier<Object> supplier = functions.get(pair.getFieldType());
                jsonData.add(("\t" + "\"" + pair.getFieldName() + "\"" + ":" + "\""+  supplier.get() + "\""));
            }
            jsonDataArray.add(jsonData.toString());
        }
        Files.writeString(Path.of("data.sql"),jsonDataArray.toString());
    }
}
