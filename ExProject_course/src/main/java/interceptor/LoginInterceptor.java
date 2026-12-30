package interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

public class LoginInterceptor extends HandlerInterceptorAdapter{
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		
		HttpSession session = request.getSession(false);
		if( session != null && session.getAttribute("user") != null ) {
			return true;
		}
		
	    if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
	        response.getWriter().print("LOGIN_REQUIRED");
	    } else {
	        response.sendRedirect(request.getContextPath() + "/login_page.do");
	    }
		
		return false;
	}

}
