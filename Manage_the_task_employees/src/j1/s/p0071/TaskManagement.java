package j1.s.p0071;

import java.util.ArrayList;

/**
 * Class kiem soat hoat dong cua Task
 *
 * Code: J1.S.P0071 Author: Son Vu Version: 1.0
 */
public class TaskManagement {

    /**
     * Khởi tạo danh sách tác vụ dưới dạng danh sách mảng để chứa dữ liệu tác vụ
     * đối tượng để hoạt động trong quy trình
     */
    public static ArrayList<Task> taskList = new ArrayList<>();

    /**
     * Them vao task moi
     *
     * @param task chứa dữ liệu nhiệm vụ sẽ được thêm vào danh sách task
     */
    public void addTask(Task task) {
        int nextId = countIDTask();
        task.setId(nextId);
        taskList.add(task);
    }

    /**
     * Dem id trong task
     *
     */
    private int countIDTask() {
       
        if (taskList.isEmpty()) {
            return 1; // Nếu taskList rỗng, trả về 1 để bắt đầu từ id = 1
        } else {
            int lastElement = taskList.size() - 1;
            return taskList.get(lastElement).getId() + 1;
        }
    }

    public boolean checkOverlaps(String date, String assignee, double from, double to) {
        for (Task task : taskList) {
            if (task.getDate().equalsIgnoreCase(date) && task.getAssigner().equalsIgnoreCase(assignee)) {
                if ((from < task.getPlanto()) && (to > task.getPlanfrom())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Xóa tác vụ có chứa id cần xóa
     *
     * @param id cua task de xoa
     */
    public void deleteTask(int id) {
        int check;
        check = 0;
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).getId() == id) {
                taskList.remove(i);
                check++;
            }
        }
        if (check == 0) {
            System.out.println("ID doesn't exist in the task list");
        }
    }

    /**
     * Hiển thị task có trong danh sách task
     */
    public void displayTask() {
        System.out.format("%-8s%-20s%-15s%-15s%-15s%-20s%-20s", "ID", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer");
        for (Task t : taskList) {
            t.display();

        }
    }

    /**
     * Tạo dữ liệu thử nghiệm cho danh sách task
     */
    public void testData() {
        taskList.add(new Task(1, 1, "Son", "27-10-2023", 8.5, 17.5, "Dev", "Leader"));
        taskList.add(new Task(2, 2, "Huy", "28-10-2023", 8.5, 17.5, "Dev", "Leader"));
        taskList.add(new Task(3, 3, "Hieu", "29-10-2023", 8.5, 17.5, "Dev", "Leader"));
    }
}
