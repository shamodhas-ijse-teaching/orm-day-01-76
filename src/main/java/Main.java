import config.FactoryConfiguration;
import entity.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 3/10/2026 9:40 AM
 * Project: Day-01
 * --------------------------------------------
 **/

// 21
// 17

public class Main {
    public static void main(String[] args) {
//        Customer customer = new Customer();
//
//        customer.getId();
//
//        try {
//            Connection connection = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/jdbc_75_db",
//                    "root",
//                    "1234"
//            );
//
//            String sql = "INSERT INTO customers (name, address) VALUES (?, ?)";
//
//            PreparedStatement pst = connection.prepareStatement(sql);
//            pst.setString(1, "shamodha");
//            pst.setString(2, "colombo");
//            pst.executeUpdate();
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
    }

    public static void saveCustomer() {
        Customer customer = new Customer();
        customer.setName("shamodha");
        customer.setAddress("colombo");

        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();
        try {
            session.save(customer);
            transaction.commit();
//            DB operation success
        } catch (Exception e) {
//            DB operation fail
            transaction.rollback();
        } finally {
            session.close();
        }
    }

    public static void getCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, 1);
        System.out.println(customer.toString());
        session.close();
    }

    public static void updateCustomer() {
        // 1
        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        try {
            Customer customer = session.get(Customer.class, 1);
            customer.setName("sahan");
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            session.close();
        }
    }

    public static void deleteCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        try {
            Customer customer = session.get(Customer.class, 1);

            session.delete(customer);

            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            session.close();
        }
    }

    public static void getAll() {
        Session session = FactoryConfiguration.getInstance().getSession();
        //
        // HQL, JPQL
        // from Customer (use classnames)
        List<Customer> list = session.createQuery(
                "from Customer",
                Customer.class // for data creation objects
        ).list();
    }
}

// select
// DAO
