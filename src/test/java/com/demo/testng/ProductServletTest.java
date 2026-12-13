package com.demo.testng;

import com.demo.model.Product;
import com.demo.service.ProductService;
import com.demo.servlet.ProductServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

public class ProductServletTest {
    private ProductService productService;
    private ProductServlet productServlet;
    private HttpServletRequest req;
    private HttpServletResponse resp;
    private HttpSession session;
    private RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        productService = mock(ProductService.class);
        productServlet = new ProductServlet(productService);
        req = mock(HttpServletRequest.class);
        resp = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("");
        when(req.getRequestDispatcher("/WEB-INF/views/products.jsp")).thenReturn(dispatcher);
    }

    @Test(groups = "smoke")
    public void testXemDanhSachKhiDaDangNhap() throws Exception { // TC_TN_06
        List<Product> fakeList = Collections.singletonList(
                new Product(1, "SP001", "Ao thun", 100000, 10, "Thoi trang"));
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn("admin");
        when(req.getParameter("action")).thenReturn(null);
        when(req.getParameter("keyword")).thenReturn(null);
        when(productService.search(null)).thenReturn(fakeList);

        productServlet.doGet(req, resp);

        verify(req).setAttribute("products", fakeList);
        verify(dispatcher).forward(req, resp);
        verify(resp, never()).sendRedirect(anyString());
    }

    @Test(groups = "regression")
    public void testTruyCapKhiChuaDangNhap() throws Exception { // TC_TN_07
        when(req.getSession(false)).thenReturn(null);

        productServlet.doGet(req, resp);

        verify(resp).sendRedirect("/login");
        verify(dispatcher, never()).forward(req, resp);
    }

    @Test(groups = "regression")
    public void testThemSanPhamGiaKhongHopLe() throws Exception { // TC_TN_08
        when(req.getParameter("id")).thenReturn(null);
        when(req.getParameter("code")).thenReturn("SP010");
        when(req.getParameter("name")).thenReturn("San pham moi");
        when(req.getParameter("price")).thenReturn("abc");
        when(req.getParameter("quantity")).thenReturn("10");
        when(req.getParameter("category")).thenReturn("PC");
        when(productService.findAll()).thenReturn(Collections.emptyList());

        productServlet.doPost(req, resp);

        verify(req).setAttribute("error", "Gia hoac so luong phai la so hop le");
        verify(dispatcher).forward(req, resp);
    }
}
