package org.example.dao.daoImpl;

import org.example.config.JdbcConfig;
import org.example.dao.EmployeeDao;
import org.example.models.Employee;
import org.example.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeDaoImpl implements EmployeeDao {

    private final Connection connection = JdbcConfig.getConnection();

    @Override
    public void createEmployee() {
        String sql = """
            CREATE TABLE IF NOT EXISTS employees (
                id SERIAL PRIMARY KEY,
                first_name VARCHAR(255) NOT NULL,
                last_name VARCHAR(255) NOT NULL,
                age INT CHECK (age > 0),
                email VARCHAR(255),
                job_id INT REFERENCES jobs(id)
            );
        """;

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
            System.out.println("Таблица employees создана/существует");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void addEmployee(Employee employee) {
        String sql = """
            INSERT INTO employees (first_name, last_name, age, email, job_id)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getAge());
            ps.setString(4, employee.getEmail());
            ps.setInt(5, employee.getJobId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void dropTable() {
        String sql = "DROP TABLE IF EXISTS employees";
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void cleanTable() {
        String sql = "TRUNCATE TABLE employees";
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateEmployee(Long id, Employee employee) {
        String sql = """
            UPDATE employees
            SET first_name = ?, last_name = ?, age = ?, email = ?, job_id = ?
            WHERE id = ?
        """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getAge());
            ps.setString(4, employee.getEmail());
            ps.setInt(5, employee.getJobId());
            ps.setLong(6, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getLong("id"));
                employee.setFirstName(rs.getString("first_name"));
                employee.setLastName(rs.getString("last_name"));
                employee.setAge(rs.getInt("age"));
                employee.setEmail(rs.getString("email"));
                employee.setJobId(rs.getInt("job_id"));
                employees.add(employee);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return employees;
    }

    @Override
    public Employee findByEmail(String email) {
        String sql = "SELECT * FROM employees WHERE email = ?";
        Employee e = null;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                e = new Employee();
                e.setId(rs.getLong("id"));
                e.setFirstName(rs.getString("first_name"));
                e.setLastName(rs.getString("last_name"));
                e.setAge(rs.getInt("age"));
                e.setEmail(rs.getString("email"));
                e.setJobId(rs.getInt("job_id"));
            }
        } catch (SQLException e1) {
            System.out.println(e1.getMessage());
        }
        return e;
    }

    @Override
    public Map<Employee, Job> getEmployeeById(Long employeeId) {
        Map<Employee, Job> result = new HashMap<>();
        String sql = """
            SELECT 
                e.id, e.first_name, e.last_name, e.age, e.email, e.job_id,
                j.position, j.profession, j.description, j.experience
            FROM employees e
            JOIN jobs j ON e.job_id = j.id
            WHERE e.id = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Employee e = new Employee();
                e.setId(rs.getLong("id"));
                e.setFirstName(rs.getString("first_name"));
                e.setLastName(rs.getString("last_name"));
                e.setAge(rs.getInt("age"));
                e.setEmail(rs.getString("email"));
                e.setJobId(rs.getInt("job_id"));

                Job j = new Job();
                j.setId(rs.getLong("job_id"));
                j.setPosition(rs.getString("position"));
                j.setProfession(rs.getString("profession"));
                j.setDescription(rs.getString("description"));
                j.setExperience(rs.getInt("experience"));

                result.put(e, j);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return result;
    }

    @Override
    public List<Employee> getEmployeeByPosition(String position) {
        List<Employee> employees = new ArrayList<>();
        String sql = """
            SELECT e.*
            FROM employees e
            JOIN jobs j ON e.job_id = j.id
            WHERE j.position = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, position);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Employee e2 = new Employee();
                e2.setId(rs.getLong("id"));
                e2.setFirstName(rs.getString("first_name"));
                e2.setLastName(rs.getString("last_name"));
                e2.setAge(rs.getInt("age"));
                e2.setEmail(rs.getString("email"));
                e2.setJobId(rs.getInt("job_id"));
                employees.add(e2);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());;
        }

        return employees;
    }
}
