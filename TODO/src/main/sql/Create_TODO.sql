CREATE DATABASE scheduleDB;

USE scheduleDB;

/*todo_listテーブル作成*/
CREATE TABLE todo_list(
id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
title VARCHAR(256) DEFAULT NULL,
task VARCHAR(512) DEFAULT NULL,
limitdate DATE DEFAULT NULL,
userid VARCHAR(64) DEFAULT NULL,
status INT DEFAULT 0
);

/*status_listテーブル作成*/
CREATE TABLE status_list(
status INT PRIMARY KEY NOT NULL,
label VARCHAR(256) DEFAULT NULL
);

SELECT * FROM todo_list;

SELECT * FROM status_list;

/*todo_listにデータ挿入*/
INSERT INTO todo_list(title, task, limitdate, userid, status)
VALUES('入所式', '入所オリエンテーションに参加', '2021-03-02', 'USER01', 2);

INSERT INTO todo_list(title, task, limitdate, userid, status)
VALUES('応募書類', '履歴書、職務経歴書を作成', '2021-06-02', 'USER01', 0);

INSERT INTO todo_list(title, task, limitdate, userid, status)
VALUES('企業選定', '指名求人から志望企業を選定', '2021-07-31', 'USER01', 0);

INSERT INTO todo_list(title, task, limitdate, userid, status)
VALUES('内定', '就職先が内定、修了翌日から出社', '2021-08-15', 'USER01', 0);

INSERT INTO todo_list(title, task, limitdate, userid, status)
VALUES('修了式', '修了オリエンテーションに参加', '2021-08-31', 'USER01', 0);

/*status_listにデータ挿入*/
INSERT INTO status_list VALUES(0, '未着手');

INSERT INTO status_list VALUES(1, '着手');

INSERT INTO status_list VALUES(2, '完了');

INSERT INTO status_list VALUES(3, '保留');

/*todo_listテーブルとstatus_listを結合して表示*/
SELECT * FROM todo_list AS td INNER JOIN status_list AS st ON td.status = st.status;


SELECT id, title, task, limitdate, userid,label, td.status FROM todo_list AS td
				LEFT OUTER JOIN status_list AS st ON st.status = td.status
                ORDER BY id;