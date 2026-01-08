package org.example.dao.daoImpl;

import org.example.config.JdbcConfig;
import org.example.dao.JobDao;
import org.example.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDaoImpl implements JobDao {
    private final Connection connection = JdbcConfig.getConnection();

    @Override
    public void createJobTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS jobs (
                id SERIAL PRIMARY KEY,
                position VARCHAR(255),
                profession VARCHAR(255),
                description TEXT,
                experience INT
            );
        """;

        try (Statement st = connection.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Таблица jobs создана/существует");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addJob(Job job) {
        String sql = "INSERT INTO jobs (position, profession, description, experience) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, job.getPosition());
            ps.setString(2, job.getProfession());
            ps.setString(3, job.getDescription());
            ps.setInt(4, job.getExperience());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Job getJobById(Long jobId) {
        String sql = "SELECT * FROM jobs WHERE id = ?";
        Job job = null;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                job = new Job();
                job.setId(rs.getLong("id"));
                job.setPosition(rs.getString("position"));
                job.setProfession(rs.getString("profession"));
                job.setDescription(rs.getString("description"));
                job.setExperience(rs.getInt("experience"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return job;
    }

    @Override
    public List<Job> sortByExperience(String ascOrDesc) {
        List<Job> jobs = new ArrayList<>();
        String order = ascOrDesc.equalsIgnoreCase("desc") ? "DESC" : "ASC";
        String sql = "SELECT * FROM jobs ORDER BY experience " + order;

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getLong("id"));
                job.setPosition(rs.getString("position"));
                job.setProfession(rs.getString("profession"));
                job.setDescription(rs.getString("description"));
                job.setExperience(rs.getInt("experience"));
                jobs.add(job);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jobs;
    }

    @Override
    public Job getJobByEmployeeId(Long employeeId) {
        String sql = """
            SELECT j.*
            FROM jobs j
            JOIN employees e ON e.job_id = j.id
            WHERE e.id = ?
        """;
        Job job = null;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                job = new Job();
                job.setId(rs.getLong("id"));
                job.setPosition(rs.getString("position"));
                job.setProfession(rs.getString("profession"));
                job.setDescription(rs.getString("description"));
                job.setExperience(rs.getInt("experience"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return job;
    }

    @Override
    public void deleteDescriptionColumn() {
        String sql = "ALTER TABLE jobs DROP COLUMN IF EXISTS description";

        try (Statement st = connection.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Колонка description удалена (если существовала)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
