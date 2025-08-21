package com.employeedb.section01;

import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class EmployeeService {

    public void showAll() {
        SqlSession session = Template.getFactory().openSession();
        try {
            EmployeeMapper mapper = session.getMapper(EmployeeMapper.class);
            List<EmployeeDTO> list = mapper.getAll();
            for (EmployeeDTO e : list) {
                System.out.println(e);
            }
        } finally {
            session.close();
        }
    }

    public void ping() {
        SqlSession session = Template.getFactory().openSession();
        try {
            EmployeeMapper mapper = session.getMapper(EmployeeMapper.class);
            System.out.println("ping = " + mapper.ping());
        } finally {
            session.close();
        }
    }
}
