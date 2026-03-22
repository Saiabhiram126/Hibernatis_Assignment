package com.vivek;

import com.vivek.entity.*;
import com.vivek.repository.*;
import com.vivek.service.*;

public class Main {

    public static void main(String[] args) {

        EmployeeRepository empRepo = new EmployeeRepository();
        ManagerRepository mgrRepo = new ManagerRepository();
        LeaveService service = new LeaveService();

        // Create Manager
        Manager m = new Manager();
        m.setName("Manager1");
        mgrRepo.save(m);

        // Create Employee
        Employee e = new Employee();
        e.setName("Vivek");
        e.setManager(m);
        empRepo.save(e);

        // Apply Leave
        LeaveRequest lr = new LeaveRequest();
        lr.setReason("Sick Leave");
        lr.setEmployee(e);

        service.applyLeave(lr);

        // Fetch History
        service.getLeaveHistory(e.getId());
    }
}