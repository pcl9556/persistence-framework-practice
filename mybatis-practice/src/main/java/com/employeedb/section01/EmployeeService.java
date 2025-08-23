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

    public void showOne(String empId) {
        SqlSession session = Template.getFactory().openSession();
        try {
            EmployeeMapper mapper = session.getMapper(EmployeeMapper.class);
            EmployeeDTO e = mapper.getOne(empId);
            if (e == null) System.out.println("해당 사번 없음: " + empId);
            else System.out.println(e);   // DTO의 toString() 사용
        } finally {
            session.close();
        }
    }

    // 총 인원 수
    public void showCount() {
        SqlSession session = Template.getFactory().openSession();
        try {
            EmployeeMapper mapper = session.getMapper(EmployeeMapper.class);
            int cnt = mapper.count();
            System.out.println("총 인원 수: " + cnt);
        } finally {
            session.close();
        }
    }
}
