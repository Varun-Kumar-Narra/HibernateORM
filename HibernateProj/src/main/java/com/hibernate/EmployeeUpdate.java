package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;

public class EmployeeUpdate {

	public static void main(String[] args) {
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		//Method1
		Employee emp = session.get(Employee.class,101);//select * from employeeinfo where empId=101;
		emp.setSalary(8500.0);
		session.merge(emp);
		//session.update(emp);//deprecated in Hibernate 6
		 
		 
		//Method2 - Using HQL (Hibernate Query Language) - applied on Model (class), not on table
		/*MutationQuery query = session.createMutationQuery("update Employee set salary=:salary where empName=:empName");
		query.setParameter("salary",6500.0);
		query.setParameter("empName","Ramu");
		query.executeUpdate();*/
		tx.commit();
		session.close();
	}

}
