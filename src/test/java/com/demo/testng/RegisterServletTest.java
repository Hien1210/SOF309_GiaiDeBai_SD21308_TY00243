package com.demo.testng;

import com.demo.service.AuthService;
import com.demo.servlet.RegisterServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class RegisterServletTest {
    private AuthService authService;
    private RegisterServlet registerServlet;
    private HttpServletRequest req;
    private HttpServletResponse resp;
    private RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        authService = mock(AuthService.class);
        registerServlet = new RegisterServlet(authService);
        req = mock(HttpServletRequest.class);
        resp = mock(HttpServletResponse.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("");
        when(req.getRequestDispatcher("/WEB-INF/views/register.jsp")).thenReturn(dispatcher);
    }

    @Test(groups = "smoke")
    public void testDangKyThanhCong() throws Exception { // TC_TN_04
        when(req.getParameter("username")).thenReturn("newuser1");
        when(req.getParameter("email")).thenReturn("new1@mail.com");
        when(req.getParameter("password")).thenReturn("Abc123");
        when(req.getParameter("confirmPassword")).thenReturn("Abc123");

        registerServlet.doPost(req, resp);

        verify(resp).sendRedirect("/login?registered=true");
    }

    @Test(groups = "regression")
    public void testDangKyTrungUsername() throws Exception { // TC_TN_05
        when(req.getParameter("username")).thenReturn("admin");
        when(req.getParameter("email")).thenReturn("x@x.com");
        when(req.getParameter("password")).thenReturn("Abc123");
        when(req.getParameter("confirmPassword")).thenReturn("Abc123");
        doThrow(new IllegalArgumentException("Username da ton tai"))
                .when(authService).register("admin", "x@x.com", "Abc123", "Abc123");

        registerServlet.doPost(req, resp);

        verify(req).setAttribute(eq("error"), anyString());
        verify(dispatcher).forward(req, resp);
        verify(resp, never()).sendRedirect(anyString());
    }
}
