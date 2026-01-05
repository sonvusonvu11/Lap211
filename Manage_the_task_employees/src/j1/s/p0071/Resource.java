package j1.s.p0071;

/**
 *
 * @author LAPTOP 247
 */
public class Resource {
    public static final double max_time=17.5;
    public static final String menu="\n========= Task program =========\n\t1.Add Task"
                + "\n\t2.Delete Task\n\t3.Display Task\n\t4.Exit";
    public static final String idinput="Enter id need to be delete";
    public static final String iomsg1="------------Add Task---------------";
    public static final String iomsg2="Requirement Name: ";
    public static final String iomsg3="Task Type: ";
    public static final String iomsg4="Date: ";
    public static final String iomsg5="From: ";
    public static final String iomsg6="To: ";
    public static final String iomsg7="Assignee: ";
    public static final String iomsg8="Reviewer: ";
    public static final String iomsgChoice="Input number must be from 1 to 4.";
    public static final String iomsgChoiceCondition="Please enter an integer number from 1 to 4.";
    public static final String iomsgInt="Please enter an integer number.";
    public static final String iomsgString="Please not enter an empty string";
    public static final String iomsgTimeFrom="Please enter time between 8 to 17";
    public static final String iomsgTimeFromCondition="Please enter a double number between 8 to 17";
    public static final String iomsgTimeTo="Please enter time between";
    public static final String iomsgTimeToCondition="Please enter a double number between";
    public static final String datematch="\\d{1,2}[-]\\d{1,2}[-]\\d{1,4}";
    public static final String wrongformat="Wrong date format!";
    public static final String dateformat="dd-mm-yyyy";
    public static final String datecondition= "Please enter the time that larger then current time.";
    public static final String dateparse="Please enter a valid date.";
}
