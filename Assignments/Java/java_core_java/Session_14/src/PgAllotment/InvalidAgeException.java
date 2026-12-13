
package PgAllotment;

public class InvalidAgeException extends Exception {

    int age;

    public InvalidAgeException(int age) {
        super("Age " + age + " is not allowed (17 to 60)");
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
