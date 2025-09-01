public class Student {
  private int rollNo;
  private String name;
  private double marks;

  // Constructor
  public Student(int rollNo, String name, double marks) {
      this.rollNo = rollNo;
      this.name = name;
      this.marks = marks;
  }

  // Getters & Setters
  public int getRollNo() { return rollNo; }
  public String getName() { return name; }
  public double getMarks() { return marks; }

  public void setName(String name) { this.name = name; }
  public void setMarks(double marks) { this.marks = marks; }

  // To display student info
  public String toString() {
      return "RollNo: " + rollNo + ", Name: " + name + ", Marks: " + marks;
  }
}
