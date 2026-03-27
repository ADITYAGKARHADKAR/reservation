package reservation;

import java.io.*;
import java.sql.*;

public class Route {
    String from_city;
    String from_country;
    String to_city;
    String to_country;

    public Route(String from_city, String from_country, String to_city, String to_country) {
        this.from_city = from_city;
        this.from_country = from_country;
        this.to_city = to_city;
        this.to_country = to_country;
    }

    public boolean checkrootcsv(String filePath) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));

            br.readLine(); 

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 4) {
                    if (data[0].trim().equalsIgnoreCase(from_city.trim()) &&
                        data[1].trim().equalsIgnoreCase(from_country.trim()) &&
                        data[2].trim().equalsIgnoreCase(to_city.trim()) &&
                        data[3].trim().equalsIgnoreCase(to_country.trim())) {

                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean checkrootdbms(String url, String user, String password) {
        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "SELECT * FROM routes WHERE from_city=? AND from_country=? AND to_city=? AND to_country=?";
            
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, from_city.trim());
            pstmt.setString(2, from_country.trim());
            pstmt.setString(3, to_city.trim());
            pstmt.setString(4, to_country.trim());

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                con.close();
                return true;
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}