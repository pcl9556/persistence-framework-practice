package com.employeedb.section01;

import java.io.Reader;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class Template {
    private static SqlSessionFactory factory;

    public static SqlSessionFactory getFactory() {
        if (factory == null) {
            try (Reader r = Resources.getResourceAsReader("config/mybatis-config.xml")) {
                factory = new SqlSessionFactoryBuilder().build(r);
            } catch (Exception e) {
                throw new RuntimeException("mybatis-config.xml 로드 실패", e);
            }
        }
        return factory;
    }
}
