package MVCPatternExample;

public class TestMVC {
    public static void main(String[] args) {
        Student model = new Student("101", "Alice", "A");
        StudentView view = new StudentView();
        StudentController controller = new StudentController(model, view);
        
        controller.updateView();
        
        controller.setStudentGrade("A+");
        System.out.println("\nAfter update:");
        controller.updateView();
    }
}
