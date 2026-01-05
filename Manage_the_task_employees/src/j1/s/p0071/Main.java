
package j1.s.p0071;

/**
 * Class represents the entry point of the task management program.
 * 
 * Code: J1.S.P0071
 * Author: Son Vu
 * Version: 1.0
 */
public class Main {
    
    /**
     * Initialize io to use method in class TaskIO 
     */    
    private static final TaskIO io= new TaskIO();
    
    /**
     * Initialize management to use method in class TaskManagement
     */
    private static final TaskManagement management= new TaskManagement();
    
    /**
     * The main method, starting point of the program.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       management.testData();
        menu();
    }
    
    /**
     * Use to control display and control task management
     */
    public static void menu(){
        /**Initialize choice to input choice of user from keyboard */
        int choice;
        
        /**Initialize tasktypeid to input task type id of user from keyboard*/
        int tasktypeid;
        
        /**Initialize id to contains id that use want to make contact from the keyboard */
        int id;
        
        /** Initialize temptask to reference a task that going to contain data will be add to the task list */
        Task temptask= new Task();
        
        while(true){
        System.out.println(Resource.menu);
        choice=io.inputchoice();
        switch(choice){
            case 1:{
                temptask=createTask();
                
                management.addTask(temptask);
                break;
            }
            case 2:{
                System.out.println(Resource.idinput);
                id=io.inputInt();
                management.deleteTask(id);
                break;
            }
            case 3:{
                management.displayTask();
                break;
            }
            case 4:{
                System.exit(0);
            }
        }
        }
    }
    
    /**
     * Use to input information to add a new task into the task list
     * 
     * @return temptask is the task that contain data going to be add to task list
     */
    public static Task createTask(){
        /**Initialize name as requirement name of task*/
        String name;
        /**Initialize tasktype as task type of task*/
        int tasktype;
        /**Initialize date as date of task*/
        String date;
        /**Initialize planfrom as time work from of task*/
        double planfrom;
        /**Initialize planto as time work to of task*/
        double planto;
        /**Initialize assignee as assignee of task*/
        String assignee;
        /**Initialize reviewer as reviewer of task*/
        String reviewer;
        
        System.out.println(Resource.iomsg1);
        System.out.print(Resource.iomsg2);
        name=io.inputString();
        System.out.print(Resource.iomsg3);
        tasktype=io.inputchoice();
        System.out.print(Resource.iomsg4);
        date=io.inputdate();
        System.out.print(Resource.iomsg5);
        planfrom=io.inputFromTime();
        System.out.print(Resource.iomsg6);        
        planto=io.inputToTime(planfrom);
        System.out.print(Resource.iomsg7);
        assignee=io.inputString();
        System.out.print(Resource.iomsg8);
        reviewer=io.inputString();
        
       
            Task temptask= new Task(0, tasktype, name, date, planfrom, planto, assignee, reviewer);
            return temptask;
        
        
        
        
        
    }
}
