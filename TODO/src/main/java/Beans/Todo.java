package Beans;

import java.io.Serializable;
import java.sql.Timestamp;

public class Todo implements Serializable{
	
	// フィールド
	private int id; // ID
	private String title; // タイトル
	private String task; // タスクの詳細
	private Timestamp limitdate; // 期限
	private String userid; // ユーザーID
	private int status; // ステータスコード
	private String label; // ステータス
	private String inputLimitdate; // 登録画面で入力された期限
	
	// アクセッサ
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getTask() {
		return task;
	}
	public void setTask(String task) {
		this.task = task;
	}
	public Timestamp getLimitdate() {
		return limitdate;
	}
	public void setLimitdate(Timestamp timestamp) {
		this.limitdate = timestamp;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getLabel() {
		return label;
	}
	public void setLabel(String label) {
		this.label = label;
	}
	public String getInputLimitdate() {
		return inputLimitdate;
	}
	public void setInputLimitdate(String inputLimitdate) {
		this.inputLimitdate = inputLimitdate;
	}
	

}
