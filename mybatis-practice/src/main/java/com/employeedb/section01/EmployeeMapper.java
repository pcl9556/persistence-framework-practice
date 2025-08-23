package com.employeedb.section01;

import java.util.List;

public interface EmployeeMapper {
    List<EmployeeDTO> getAll();

    EmployeeDTO getOne(String empId);
    int count();
}

