package ClassPractices;
public class Person {
    String name;

   public void displayName(String name){
    this.name = name;
   }

   public class Student extends Person{
 public void displayGrade(double grade){
    System.out.println(grade);
 }

   }
    public static void main(String[] args) {
      
     Student stu = new Student();
     stu.name("abebe") ;
     stu.grade(3.95);

    }
}


// Create a class Person with: - variable name - method displayName()
// Create a class Student that inherits from Person and adds: - variable grade - method
// displayGrade()
// Create an object of Student and call both methods.
