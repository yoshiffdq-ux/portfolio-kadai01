package todo.web;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import Beans.Todo;
import DAO.TodoDAO;

/**
 * Servlet implementation class DetailServlet
 */
@WebServlet("/DetailServlet")
public class DetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DetailServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /*タスク詳細を取得する（detail.jspへフォワード）*/
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// リクエストパラメータから選択したタスク番号idを取得する
		int id = Integer.parseInt(request.getParameter("id"));
		
		Todo dto;
		if(id >= 1) { // id が１以上ならば
			try(TodoDAO dao = new TodoDAO()){
				// タスク番号に示された1件のタスク内容を取得
				dto = dao.detail(id);
			}catch(Exception e) {
				throw new ServletException(e);
			}
		}else {
			// id が０ならば新規なのでデータは取得せず、空のTODOインスタンスを取得
			dto = new Todo();
			dto.setId(0); // id は０に設定
		}
		
		// 取得したtodo_listテーブルのデータをリクエスト属性へ格納する
		request.setAttribute("todo", dto);
		
		// タスク詳細を表示する（detail.jspへフォワード）
		RequestDispatcher rd = request.getRequestDispatcher("detail.jsp");
		rd.forward(request, response);
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
