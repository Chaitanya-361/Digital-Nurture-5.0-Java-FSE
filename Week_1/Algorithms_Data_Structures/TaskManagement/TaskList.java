package TaskManagement;

class Node {
    Task task;
    Node next;
    Node(Task t) { task = t; next = null; }
}

public class TaskList {
    private Node head;

    public void add(Task t) {
        Node newNode = new Node(t);
        if(head == null) { head = newNode; return; }
        Node curr = head;
        while(curr.next != null) curr = curr.next;
        curr.next = newNode;
    }
    public Task search(String taskId) {
        Node curr = head;
        while(curr != null) {
            if(curr.task.getTaskId().equals(taskId)) return curr.task;
            curr = curr.next;
        }
        return null;
    }
    public void traverse() {
        Node curr = head;
        while(curr != null) {
            System.out.println(curr.task);
            curr = curr.next;
        }
    }
    public void delete(String taskId) {
        if(head == null) return;
        if(head.task.getTaskId().equals(taskId)) { head = head.next; return; }
        Node curr = head;
        while(curr.next != null && !curr.next.task.getTaskId().equals(taskId)) {
            curr = curr.next;
        }
        if(curr.next != null) curr.next = curr.next.next;
    }
    
    public static void main(String[] args) {
        TaskList list = new TaskList();
        list.add(new Task("T1", "Design DB", "Pending"));
        list.add(new Task("T2", "Develop API", "In Progress"));
        
        list.traverse();
        list.delete("T1");
        System.out.println("After deletion:");
        list.traverse();
    }
}
