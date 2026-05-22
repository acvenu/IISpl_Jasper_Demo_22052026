package com.iispl.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.iispl.entity.Account;
import com.iispl.util.HibernateUtil;

public class AccountDAO{

    public Account getAccountByNumber(String accountNumber) {

        Session session = null;
        Account account = null;

        try {
           
            session = HibernateUtil.getSessionFactory().openSession();

            String hql = "FROM Account a WHERE a.accountNumber = :accNum";

            Query<Account> query = session.createQuery(hql, Account.class);
            query.setParameter("accNum", accountNumber);

        
            account = query.uniqueResult();

            if (account != null) {
                System.out.println("Account found: " + account.getAccountHolder());
                System.out.println("Total cheques: " + account.getCheques().size());
            } else {
                System.out.println("No account found for: " + accountNumber);
            }

        } catch (Exception e) {
            System.out.println("Error in getAccountByNumber: " + e.getMessage());
            e.printStackTrace();
        } finally {
           
            if (session != null) {
                session.close();
            }
        }

        return account;
    }
}