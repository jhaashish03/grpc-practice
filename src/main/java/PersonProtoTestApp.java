import models.practice.Person;
import org.slf4j.Logger;

public class PersonProtoTestApp {

  private static final Logger log = org.slf4j.LoggerFactory.getLogger(PersonProtoTestApp.class);

  public static void main(String[] args) {

    Person person1 = Person.newBuilder()
        .setName("ashish")
        .setAge(25).build();
    Person person2 = Person.newBuilder().setName("Raj")
        .setAge(25).build();
    log.info("Person1: {}", person1);
    log.info("Person2: {}", person2);
    log.info("Person1 == Person2: {}", person1.equals(person2));
    log.info("Person1 string representation: {}", person1.toString());
    log.info("Person1==Person2: {}",person1==person2);

   person1= person1.newBuilderForType().setName("Raj")
        .setAge(25).build();
    log.info("Person1 after change: {}", person1);
    log.info("Person1==Person2: {}",person1==person2);
    log.info("Person1 equals Person2: {}", person1.equals(person2));


  }
}
