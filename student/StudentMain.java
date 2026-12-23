package org.student;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentMain {
	public static void main(String[] args) {
		Configuration configuration = new Configuration();
		configuration.configure("student.cfg.xml");
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		Session session = sessionFactory.openSession();

		String[] names = {
			"Mayur", "Aarav", "Priya", "Rohan", "Sneha",
			"Siddharth", "Ananya", "Vikram", "Pooja", "Aditya",
			"Neha", "Karan", "Riya", "Amit", "Kavya",
			"Rahul", "Divya", "Nikhil", "Shruti", "Pranav",
			"Meera", "Arjun", "Tanvi", "Saurabh", "Isha",
			"Omkar", "Komal", "Harsh", "Sakshi", "Varun",
			"Swati", "Kunal", "Bhavna", "Akash", "Nisha",
			"Tejas", "Pallavi", "Gaurav", "Minal", "Vivek",
			"Radhika", "Shubham", "Aishwarya", "Manish", "Juhi",
			"Deepak", "Sonal", "Yash", "Vaishali", "Nitin"
		};

		String[] cities = {
			"Pune", "Mumbai", "Nashik", "Nagpur", "Jalgaon",
			"Thane", "Kolhapur", "Solapur", "Satara", "Sangli",
			"Chhatrapati Sambhajinagar", "Amravati", "Nanded", "Akola", "Dhule",
			"Latur", "Ahmednagar", "Chandrapur", "Wardha", "Beed",
			"Pune", "Mumbai", "Nashik", "Indore", "Bhopal",
			"Surat", "Ahmedabad", "Vadodara", "Rajkot", "Jaipur",
			"Delhi", "Noida", "Bengaluru", "Hyderabad", "Chennai",
			"Kochi", "Kolkata", "Lucknow", "Kanpur", "Patna",
			"Udaipur", "Mysuru", "Coimbatore", "Navi Mumbai", "Pimpri",
			"Panvel", "Kalyan", "Ratnagiri", "Jodhpur", "Gwalior"
		};

		double[] marks = {
			88.5, 91.0, 76.5, 84.0, 79.5,
			92.5, 68.0, 74.5, 81.0, 86.5,
			90.0, 77.5, 83.0, 69.5, 94.0,
			72.0, 85.5, 80.0, 89.5, 75.0,
			93.5, 67.5, 82.0, 78.5, 95.0,
			71.0, 84.5, 73.5, 87.0, 66.5,
			89.0, 76.0, 91.5, 80.5, 74.0,
			85.0, 70.5, 88.0, 79.0, 83.5,
			92.0, 77.0, 86.0, 72.5, 90.5,
			69.0, 81.5, 94.5, 75.5, 87.5
		};

		Transaction transaction = session.beginTransaction();

		for (int i = 0; i < names.length; i++) {
			Student student = new Student();
			student.setName(names[i]);
			student.setCity(cities[i]);
			student.setMarks(marks[i]);
			session.save(student);
		}

		transaction.commit();
		session.close();
		sessionFactory.close();
		System.out.println(names.length + " Students Saved Successfully");
	}
}