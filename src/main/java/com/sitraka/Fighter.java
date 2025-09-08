public class Fighter extends Palmares {
    String id;
    String firstName;
    String lastName;
    String fighterName;
    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFighterName() {
        return fighterName;
    }

    double weight;

    public Fighter(String id, String firstName, String lastName, String fighterName, double weight) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fighterName = fighterName;
        this.weight = weight;
    }
}
