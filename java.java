
import java.util.*;

/**
 * Starter template for a Java program. File: java.java
 *
 * Simple command-line demo: - greet <name>
 * - add <a> <b>
 */
class Schema {

    String name;
    Date date;
    int age;
    int id;
};

class Scora {
 void commit(){
  System.out.println("writing to file");

 }
    private Schema schema;
    int db_size = 20;
    Schema DB_data[] = new Schema[db_size];
    int db_index = 0;
    

    Scora(Schema schema, int db_size) {
        this.db_size = db_size;
        System.out.println(schema);
        this.schema = schema;
    }

    @Override
    public String toString() {
        return "hello";
    }

    public Schema craate(Schema data) {
        data.id = this.db_index + 1;
        System.out.println(data.id);
        this.DB_data[db_index] = data;
        this.db_index = this.db_index + 1;
        System.out.println(this.db_index);
        System.out.println(this.DB_data);
        
        return data;

    }

    public Schema update(int id, Schema data) {
        Schema prevData = this.DB_data[id];
        data.id = prevData.id;
        this.DB_data[id] = data;
        this.db_index = this.db_index + 1;

        return data;
    }

    public void delete(String data) {

    }

    public Schema[] find(String filter ) {
      System.out.println(filter);
        return this.DB_data;
    }

}

class java {

    public static void main(String[] args) {
        Schema schema = new Schema();
        Schema s1 = new Schema();

        Schema s2 = new Schema();
        Schema s3 = new Schema();
        Schema s4 = new Schema();
        Scora newScora = new Scora(schema, 10);
        schema.age = 25;
        schema.date = new Date();
        schema.id = 0;
        schema.name = "John Doe";

        s1.age = 1;
        s1.date = new Date();

        s1.name = "bella Doe";

        s2.age = 25;
        s2.date = new Date();

        s2.name = "santa Doe";

        s3.age = 25;
        s3.date = new Date();

        s3.name = "jane Doe";

        s4.age = 25;
        s4.date = new Date();

        s4.name = "savaer Doe";
        Schema data = newScora.craate(schema);
        newScora.craate(s1);
        newScora.craate(s2);
        newScora.craate(s3);

        newScora.craate(s4);

        Schema[] arr = newScora.find("name:hello,");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("Name: " + data.toString() + data);

    }

}
