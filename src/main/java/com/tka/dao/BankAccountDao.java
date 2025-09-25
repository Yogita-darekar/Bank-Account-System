package com.tka.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class BankAccountDao {
	String msg = "";
	Transaction tr = null;
	BankAccount bankAccount = null;

	public String createAccount(BankAccount account) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		try {

			 tr = session.beginTransaction();
			session.save(account);
			tr.commit();
			msg = "Account Created Successfully !!";
		} catch (Exception e) {
			e.printStackTrace();
			msg = "Something went wrong";
		} finally {
			session.close();
		}
		return msg;
	}

	public BankAccount showAccount(int id) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		try {
	        bankAccount = session.get(BankAccount.class, id);
	        if (bankAccount == null) {
	            System.out.println("No account found with ID: " + id);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    	System.out.println("Something went wrong.");
	    } finally {
	        session.close(); 
	    }
		return bankAccount;
	}

	public String deleteAccount(int id) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		tr = session.beginTransaction();
		try {
			 bankAccount = session.get(BankAccount.class, id);
			if (bankAccount != null) {
	            session.delete(bankAccount);
	            msg = "Account deleted Successfully !!";
	        } else {
	            msg = "No account found with ID: " + id;
	        }
			tr.commit();
		} catch (Exception e) {
			if (tr != null) tr.rollback(); 
	        e.printStackTrace();
	        msg = "Something went wrong";
		}
		finally {
			session.close();
		}
		return msg;

	}

	public String updateAccount(int id, String newName, double newBalance) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		tr = session.beginTransaction();
		try
		{
			bankAccount = session.get(BankAccount.class, id);
			if (bankAccount != null) {
	            bankAccount.setAccHolderName(newName);
	            bankAccount.setBalance(newBalance);
	            session.update(bankAccount);
	            tr.commit();
	            msg = "Account Updated Successfully !!";
	        } else {
	            msg = "No account found with ID: " + id;
	        }
		} catch (Exception e) {
			if (tr != null) tr.rollback(); 
	        e.printStackTrace();
	        msg = "Something went wrong";
		}
		finally {
			session.close();
		}
		
		return msg;
	}
}
