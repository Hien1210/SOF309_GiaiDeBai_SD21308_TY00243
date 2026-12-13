package com.demo.testng;

import com.demo.model.User;
import com.demo.service.AuthService;
import com.demo.servlet.LoginServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class LoginServletTest {
    private AuthService authService;
    private LoginServlet loginServlet;
    private HttpServletRequest req;
    private HttpServletResponse resp;
    private HttpSession session;
    private RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        authService = mock(AuthService.class);
        loginServlet = new LoginServlet(authService);
        req = mock(HttpServletRequest.class);
        resp = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("");
        when(req.getSession(true)).thenReturn(session);
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp")).thenReturn(dispatcher);
    }

    @Test(groups = "smoke")
    public void testLoginThanhCong() throws Exception { // TC_TN_01
        User fakeUser = new User(1, "admin", "a@a.com", "Admin@123", "ADMIN", true);
        when(req.getParameter("username")).thenReturn("admin");
        when(req.getParameter("password")).thenReturn("Admin@123");
        when(authService.login("admin", "Admin@123")).thenReturn(fakeUser);

        loginServlet.doPost(req, resp);

        verify(session).setAttribute("currentUser", fakeUser);
        verify(resp).sendRedirect("/products");
    }

    @Test(groups = "regression")
    public void testLoginSaiMatKhau() throws Exception { // TC_TN_02
        when(req.getParameter("username")).thenReturn("admin");
        when(req.getParameter("password")).thenReturn("SaiRoi");
        when(authService.login("admin", "SaiRoi"))
                .thenThrow(new IllegalArgumentException("Sai mat khau"));

        loginServlet.doPost(req, resp);

        verify(req).setAttribute(eq("error"), anyString());
        verify(dispatcher).forward(req, resp);
        verify(resp, never()).sendRedirect(anyString());
    }

    @Test(groups = "regression")
    public void testLoginTaiKhoanBiKhoa() throws Exception { // TC_TN_03
        when(req.getParameter("username")).thenReturn("lockeduser");
        when(req.getParameter("password")).thenReturn("Lock@123");
        when(authService.login("lockeduser", "Lock@123"))
                .thenThrow(new IllegalStateException("Tai khoan da bi khoa"));

        loginServlet.doPost(req, resp);

        verify(req).setAttribute("error", "Tai khoan da bi khoa");
        verify(dispatcher).forward(req, resp);
    }
}
