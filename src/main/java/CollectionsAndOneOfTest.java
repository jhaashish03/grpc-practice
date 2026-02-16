import models.practice.*;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsAndOneOfTest {

  private static final Logger log = org.slf4j.LoggerFactory.getLogger(CollectionsAndOneOfTest.class);

  public static void main(String[] args) {

    Map<Integer, Person> contacts = new HashMap<>();
    contacts.put(1,Person.newBuilder().setAge(25).setName("Ashish").build());
    contacts.put(2,Person.newBuilder().setAge(26).setName("Shah").build());

 Account account=   Account.newBuilder().addAllRoles(List.of(Role.ADMIN,Role.TESTER))
        .putAllContacts(contacts).setCredentials(Credentials.newBuilder().setEmail(
            Email.newBuilder().setEmail("a@gmai.com").setPassword("adhiss").build()).build()).build();
  log.info("account={}", account);
  }
}
