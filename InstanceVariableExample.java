class InstanceVariableExample {
    String name;     // instance variable
    int rollNo;      // instance variable

    InstanceVariableExample(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        InstanceVariableExample s1 =
                new InstanceVariableExample("Amit", 101);
        InstanceVariableExample s2 =
                new InstanceVariableExample("Neha", 102);

        s1.display();
        s2.display();
    }
}
