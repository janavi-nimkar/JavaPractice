package json;

// MyObject.java
public class ObjectClass {
    private String name;
    private int value;

    public ObjectClass() {}

    public ObjectClass(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String toString() {
        return "MyObject{name='" + name + "', value=" + value + '}';
    }
}

