package com.employeedb.section01;

import java.util.List;

public interface EmployeeMapper {
    List<EmployeeDTO> getAll();

    int ping();
}

