package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class LeaveService {

    private LeaveRequestRepository leaveRepo = new LeaveRequestRepository();

    public void applyLeave(LeaveRequest lr) {
        lr.setStatus("PENDING");
        leaveRepo.save(lr);
    }

    public void approveLeave(int leaveId) {
        LeaveRequest lr = leaveRepo.findById(leaveId);
        if (lr != null) {
            lr.setStatus("APPROVED");
            leaveRepo.save(lr);
        }
    }

    public void rejectLeave(int leaveId) {
        LeaveRequest lr = leaveRepo.findById(leaveId);
        if (lr != null) {
            lr.setStatus("REJECTED");
            leaveRepo.save(lr);
        }
    }

    public void getLeaveHistory(int empId) {
        List<LeaveRequest> list = leaveRepo.findByEmployee(empId);
        list.forEach(l ->
                System.out.println(l.getReason() + " - " + l.getStatus()));
    }
}