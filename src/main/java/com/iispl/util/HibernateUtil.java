package com.iispl.util;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.iispl.entity.Account;
import com.iispl.entity.Cheque;


public class HibernateUtil {

	private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

	private static SessionFactory buildSessionFactory() {
		try {
			Configuration cfg = new Configuration();
			
			Properties props = new Properties();
			props.put("hibernate.connection.driver_class", "org.postgresql.Driver");
			props.put("hibernate.connection.url", "jdbc:postgresql://localhost:5432/jasper_demo");
			props.put("hibernate.connection.username", "postgres");
			props.put("hibernate.connection.password", "postgres123");

			props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
			props.put("hibernate.show_sql", "true");
			props.put("hibernate.hbm2ddl.auto", "update");

			cfg.setProperties(props);
			cfg.addAnnotatedClass(Cheque.class);
			cfg.addAnnotatedClass(Account.class);
			

			return cfg.buildSessionFactory();

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	public static SessionFactory getSessionFactory() {
		return SESSION_FACTORY;
	}
}