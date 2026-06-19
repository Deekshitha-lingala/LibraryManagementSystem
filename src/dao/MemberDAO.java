package dao;

import model.Member;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberDAO {

    public void addMember(Member member) {

        String sql =
                "INSERT INTO members(name,email) VALUES(?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, member.getName());
            ps.setString(2, member.getEmail());

            ps.executeUpdate();

            System.out.println("Member Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewMembers() {

        String sql = "SELECT * FROM members";

        try (
                Connection con = DBConnection.getConnection();
                java.sql.Statement st = con.createStatement();
                java.sql.ResultSet rs = st.executeQuery(sql)
        ) {

            System.out.println("\nMembers List:");
            System.out.println("-------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("member_id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateMemberEmail(int memberId, String email) {

        String sql =
                "UPDATE members SET email=? WHERE member_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, email);
            ps.setInt(2, memberId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Updated Successfully!");
            } else {
                System.out.println("Member Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteMember(int memberId) {

        String sql =
                "DELETE FROM members WHERE member_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, memberId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Deleted Successfully!");
            } else {
                System.out.println("Member Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
