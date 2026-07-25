package kadai_007;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Posts_Chapter07 {

	public static void main(String[] args) {
	
		Connection con = null;
		PreparedStatement statement = null;
		
		String[][] postList = {
			{"1003","2023-02-08","昨日の夜は徹夜でした・・","13"},
			{"1002","2023-02-08","お疲れ様です！","12"},
			{"1003","2023-02-09","今日も頑張ります！","18"},
			{"1001","2023-02-09","無理は禁物ですよ！","17"},
			{"1002","2023-02-10","明日から連休ですね！","20"}	
		};
		
		try {
			con = DriverManager.getConnection(
				"jdbc:mysql://localhost/challenge_java",
				"root",
				"sannta1231"
			);
			
			System.out.println("データベース接続成功："+ con);
			System.out.println("レコード追加を実行します");
			
			String sql = "INSERT INTO posts (user_id, posted_at, post_content, likes) VALUES (?,?,?,?)";
			statement = con.prepareStatement(sql);
			
			int rowCnt =0;
			for(int i=0; i<postList.length; i++) {
				statement.setString(1,postList[i][0]);
				statement.setString(2,postList[i][1]);
				statement.setString(3,postList[i][2]);
				statement.setString(4,postList[i][3]);
				statement.executeUpdate();
				rowCnt++;
			}
			System.out.println(rowCnt+"件のレコードが追加されました");
			
			int searchUserId = 1002;
			sql = "SELECT posted_at, post_content, likes FROM posts WHERE user_id = ?;";
			statement = con.prepareStatement(sql);
			statement.setInt(1,searchUserId);
			ResultSet result = statement.executeQuery();
			
			System.out.println("ユーザーIDが"+searchUserId+"のレコードを検索しました");
			
			while(result.next()) {
				Date postedAt = result.getDate("posted_at");
				String postContent = result.getString("post_content");
				int likes = result.getInt("likes");
				System.out.println(result.getRow() + "件目:" + "投稿日時=" + postedAt + "/投稿内容=" + postContent + "/いいね数=" + likes);
			}
		} catch(SQLException e) {
			System.out.println("エラー発生：" + e.getMessage());
		} finally {
			if(statement!= null) {
				try {statement.close();} catch (SQLException ignore) {}
			}
			if(con!= null) {
				try {con.close();} catch (SQLException ignore) {}
			}
		}
	}
}
