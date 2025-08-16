package config;

public class DBConfig {
    private String url = "jdbc:postgresql://localhost:5432/CarRentalDB";
    private  String username = "postgres";
    private  String password = "0000";

    public String getUrl() {
        return url;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
