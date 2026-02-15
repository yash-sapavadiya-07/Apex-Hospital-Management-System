package hospital;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String ailment;

    public Patient(int id, String name, int age, String gender, String ailment) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.ailment = ailment;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getAilment() {
        return ailment;
    }

    @Override
    public String toString() {
        return "Patient [ID=" + id + ", Name=" + name + ", Age=" + age + ", Gender=" + gender + ", Ailment=" + ailment + "]";
    }
}
