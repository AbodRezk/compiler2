package Classes;

public class Scope {
    int number;
    Scope parent;

    public Scope(int number, Scope parent) {
        this.number = number;
        this.parent = parent;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Scope getParent() {
        return parent;
    }

    public void setParent(Scope parent) {
        this.parent = parent;
    }
}
