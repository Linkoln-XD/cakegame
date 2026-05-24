package com.cartesting.cakegame;

import java.sql.*;

public class DBTools {
    private static final String url = "jdbc:postgresql://localhost:5432/postgres";
    private static final String user = "postgres";
    private static final String password = "12345";

    /**
     * Push to DB your score
     * @param score is integer
     */
    public static void setScore(int score) {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement st = connection.createStatement()) {
            st.executeUpdate("insert into records values (" + score + ")");
            connection.setAutoCommit(true);
        } catch (SQLException e){
            System.out.println("SQL FATAL MEGA SUPER ERROR\n WARNING!!!!!!\n Why you kill postgres?");
        }
    }

    /**
     * Get max score from DB
     * @return integer score
     */
    public static int getScore(){
        int score = 0;
        try (Connection connection = DriverManager.getConnection(url, user, password);
        Statement st = connection.createStatement()){
            ResultSet rs = st.executeQuery("select * from records order by score desc");
            rs.next();
            score = rs.getInt("score");
            connection.setAutoCommit(true);
        } catch (SQLException e){
            score = ScoreSerializer.loadScore(0);
            System.out.println("ERR rec (the table is doesn't exists, please don't worry, the game will create it by itself)");
        }
        return score;
    }

    public DBTools(){initializeDB();}

    /**
     * Method for initialize a new DB
     */
    public void initializeDB(){
        if(!isDBExists()){
            createDB();
        }

        try (Connection con = DriverManager.getConnection(url, user, password)){
            String sqlExecute = """
                    CREATE TABLE IF NOT EXISTS records (
                        score INTEGER NOT NULL
                    )
                    """;
            try (Statement st = con.createStatement()){
                st.execute(sqlExecute);
            }
        } catch (SQLException e) {
            System.out.println("ERR with DB1");
        }
    }

    private boolean isDBExists() {
        try (Connection con = DriverManager.getConnection(url, user, password)){
            try (ResultSet rs = con.getMetaData().getCatalogs()){
                while (rs.next()){
                    String dbName = rs.getString(1);
                    if("postgres".equalsIgnoreCase(dbName)){
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("ERR with DB2");
        }
        return false;
    }

    private void createDB(){
        try (Connection con = DriverManager.getConnection(url, user, password)){
            try (Statement st = con.createStatement()) {
                st.execute("CREATE DATABASE postgres");
            }
        } catch (SQLException e) {
            System.out.println("ERR with DB3");
        }
    }
}
