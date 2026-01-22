class StudentDetails {
    static String collegeName = "ABC Engineering College"; // static variable
    String name;
    int rollNo;

    StudentDetails(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Name        : " + name);
        System.out.println("Roll No     : " + rollNo);
    }

    public static void main(String[] args) {
        StudentDetails s1 = new StudentDetails("Rahul", 101);
        s1.display();
    }
}
