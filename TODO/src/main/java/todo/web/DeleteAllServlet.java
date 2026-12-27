package todo.web;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import DAO.TodoDAO;

/**
 * Servlet implementation class DeleteAllServlet
 */
@WebServlet("/DeleteAllServlet")
public class DeleteAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteAllServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /*全部のデータを削除する（SearchServletへフォワード）*/
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		try(TodoDAO dao = new TodoDAO()){
			// タスク番号に示された1件のデータを削除する
			dao.deleteAll();
		}catch(Exception e) {
			throw new ServletException(e);
		}
		
		// 1件の削除後のスタスク一覧を画面表示する
		RequestDispatcher rd = request.getRequestDispatcher("/SearchServlet");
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
