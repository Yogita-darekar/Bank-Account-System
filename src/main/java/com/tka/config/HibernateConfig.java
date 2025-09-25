package com.tka.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.BankAccount;

public class HibernateConfig {

	public static SessionFactory getSessionFactory() {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(BankAccount.class);
		SessionFactory sessionFactory = cfg.buildSessionFactory();

		return sessionFactory;

	}

}
