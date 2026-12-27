package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Beans.Todo;

public class TodoDAO extends DAO {
	
	/* todo_listテーブルの全データを取得する */
	public List<Todo> todoList() throws Exception{
		List<Todo> returnList = new ArrayList<Todo>();
		
		// SQL文の作成してsqlに代入
		// SQL文を"+"で繋いでいるので半角スペースを空けること
		String sql = "SELECT id, title, task, limitdate, userid, "
				+ "label, td.status FROM todo_list AS td "
				+ "LEFT OUTER JOIN status_list AS st "
				+ "ON st.status = td.status "
				+ "ORDER BY id";
		
		// プリペアステートメントを取得し、実行SQLを渡す
		PreparedStatement statement = getPreparedStatement(sql);
		// SQLを実行してその結果を取得する
		ResultSet rs = statement.executeQuery();
		// 検索結果の行数分フェッチを行い、取得結果をTodoクラスのインスタンスdtoのリストに格納する
		while(rs.next()) {
			Todo dto = new Todo();
			dto.setId(rs.getInt("id"));
			dto.setTitle(rs.getString("title"));
			dto.setTask(rs.getString("task"));
			dto.setLimitdate(rs.getTimestamp("limitdate"));
			dto.setUserid(rs.getString("userid"));
			dto.setLabel(rs.getString("label"));
			returnList.add(dto);
		}
		return returnList;	
	}

	
	/*指定されたタスク番号のタスクデータを取得する*/
	public Todo detail(int id) throws Exception{
		String sql = "SELECT id, title, task, limitdate, userid, "
				+ "label, td.status FROM todo_list AS td "
				+ "LEFT OUTER JOIN status_list AS st "
				+ "ON st.status = td.status WHERE id = ?";
		// プリペアステートメントを取得し、実行SQLを渡す
		PreparedStatement statement = getPreparedStatement(sql);
		statement.setInt(1, id);
		// SQLを実行してその結果を取得する
		ResultSet rs = statement.executeQuery();
		// 検索結果をTodoクラスのインスタンスdto へ格納する
		Todo dto = new Todo();
		while(rs.next()) {
			// クエリー結果をDTOへ格納
			dto.setId(rs.getInt("id"));
			dto.setTitle(rs.getString("title"));
			dto.setTask(rs.getString("task"));
			dto.setLimitdate(rs.getTimestamp("limitdate"));
			dto.setUserid(rs.getString("userid"));
			dto.setLabel(rs.getString("label"));
			dto.setStatus(rs.getInt("status"));
		}
		return dto;
	}
	
	/*指定されたタスク番号のタスクを削除する*/
	public int delete(int id) throws Exception{
		String sql = "DELETE FROM todo_list WHERE id = ?";
		
		//SQLを実行してその結果を取得する
		int result = 0;
		try {
			// プリペアステートメントを取得し、実行SQLを渡す
			PreparedStatement statement = getPreparedStatement(sql);
			statement.setInt(1, id);
			result = statement.executeUpdate();
			// コミットを行う
			super.commit();
			
		}catch(Exception e){
			// 例外の場合ロールバックを行いスローした例外はデータオブジェクトから脱出する
			super.rollback();
			throw e;
		}
		return result;
	}
	
	/* todo_listテーブルの内容を全部削除する*/
	public int deleteAll() throws Exception{
		String sql = "DELETE FROM todo_list";
		
		//SQLを実行してその結果を取得する
		int result = 0;
		try {
			// プリペアステートメントを取得し、実行SQLを渡す
			PreparedStatement statement = getPreparedStatement(sql);
			result = statement.executeUpdate();
			// コミットを行う
			super.commit();
			
		}catch(Exception e){
			// 例外の場合ロールバックを行いスローした例外はデータオブジェクトから脱出する
			super.rollback();
			throw e;
		}
		return result;
	}

	
	/*タスクを新規登録処理する*/
	public int registerInsert(Todo dto) throws Exception{
		String sql = "INSERT INTO todo_list (title, task, limitdate, "
				+ "userid, status) VALUES (?, ?, ?, ?, ?)";
		
		// SQLを実行してその結果を取得する
		int result = 0;
		try {
			// プリペアステートメントを取得し、実行SQLを渡す
			PreparedStatement statement = getPreparedStatement(sql);
			statement.setString(1, dto.getTitle());
			statement.setString(2, dto.getTask());
			
			// limitdate は Timestamp 型のため、String型の inputLimitdate をSQLに埋め込む
			statement.setString(3, dto.getInputLimitdate());
			statement.setString(4, dto.getUserid());
			statement.setInt(5, dto.getStatus());
			result = statement.executeUpdate();
			
			// コミットを行う
			super.commit();
			
		}catch(Exception e){
			
			// 例外の場合ロールバックを行いスローした例外はデータオブジェクトから脱出する
			super.rollback();
			throw e;
		}
		return result;
	}
	
	/*指定されたタスク番号のタスクを更新する*/
	public int registerUpdate(Todo dto)throws Exception{
		String sql = "UPDATE todo_list SET title = ?, task = ?, limitdate = ?, "
				+ "userid = ?, status = ? WHERE id = ?";
		
		// SQLを実行してその結果を取得する
		int result = 0;
		try {
			
			// プリペアステートメントを取得し、実行SQLを渡す
			PreparedStatement statement = getPreparedStatement(sql);
			statement.setString(1, dto.getTitle());
			statement.setString(2, dto.getTask());
			
			// limitdate は Timestamp 型のため、String型の inputLimitdate をSQLに埋め込む
			statement.setString(3, dto.getInputLimitdate());
			statement.setString(4, dto.getUserid());
			statement.setInt(5, dto.getStatus());
			statement.setInt(6, dto.getId());
			result = statement.executeUpdate();
			
			// コミットを行う
			super.commit();
			
		}catch(Exception e){
			
			// 例外の場合ロールバックを行いスローした例外はデータオブジェクトから脱出する
			super.rollback();
			throw e;
		}
		return result;
	}
}

