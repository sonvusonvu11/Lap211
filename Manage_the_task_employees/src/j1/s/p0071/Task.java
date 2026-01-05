/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package j1.s.p0071;

/**
 * Khởi tạo việc sử dụng đối tượng tác vụ trong danh sách tác vụ và một số phương thức tác vụ cơ bản
 * 
 * Code: J1.S.P0071
 * Author: Son Vu
 * Version: 1.0
 */
public class Task {
     /**
     * Khởi tạo id của công việc
     */
    int id;
    
    /**
     * Khởi tạo Loại Công việc của công việc
     */
    String taskTypeID;
    
    /**
     * Khởi tạo Tên Yêu cầu của công việc
     */
    String requirementName;
    
    /**
     * Khởi tạo ngày của công việc
     */
    String date;
    
    /**
     * Khởi tạo thời gian bắt đầu kế hoạch của công việc
     */
    double planfrom;
    
    /**
     * Khởi tạo thời gian kết thúc kế hoạch của công việc
     */
    double planto;
    
    /**
     * Khởi tạo người giao việc của công việc
     */
    String assigner;
    
    /**
     * Khởi tạo người xem xét công việc
     */
    String reviewer;

    public Task() {
    }
    
    /**
     * Constructor của lớp công việc để tạo công việc mới
     * 
     * @param id
     * @param taskTypeID
     * @param requirementName
     * @param date
     * @param planfrom
     * @param planto
     * @param assigner
     * @param reviewer 
     */
    public Task(int id, int taskTypeID, String requirementName, String date, double planfrom, double planto, String assigner, String reviewer) {
        this.id = id;
        setTaskTypeID(taskTypeID);
        this.requirementName = requirementName;
        this.date = date;
        this.planfrom = planfrom;
        this.planto = planto;
        this.assigner = assigner;
        this.reviewer = reviewer;
    }
     
  
    //Getter method
    public int getId() {
        return id;
    }

    public String getTaskTypeID() {
        return taskTypeID;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public String getDate() {
        return date;
    }

    public double getPlanfrom() {
        return planfrom;
    }

    public double getPlanto() {
        return planto;
    }

    public String getAssigner() {
        return assigner;
    }

    public String getReviewer() {
        return reviewer;
    }
    
    //Setter method
    public void setId(int id) {
        this.id = id;
    }

    public void setTaskTypeID(int id) {
        String tasktype=null;
        switch(id){
            case 1:{
                tasktype="Code";
                break;
            }
            case 2:{
                tasktype="Test";
                break;
            }
            case 3:{
                tasktype="Design";
                break;
            }
            case 4:{
                tasktype="Review";
                break;
            }
        }
        this.taskTypeID = tasktype;
    }

    public void setRequirementName(String requirementName) {
        this.requirementName = requirementName;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPlanfrom(float planfrom) {
        this.planfrom = planfrom;
    }

    public void setPlanto(float planto) {
        this.planto = planto;
    }

    public void setAssigner(String assigner) {
        this.assigner = assigner;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }
    
    /**
     * Display data of the task
     */
    public void display(){
        System.out.format("\n%-8d%-20s%-15s%-15s%-15.1f%-20s%-20s",
                id,requirementName,taskTypeID,date,(planto-planfrom),assigner,reviewer);
    }
}
