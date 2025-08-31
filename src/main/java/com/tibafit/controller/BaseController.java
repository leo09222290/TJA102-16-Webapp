package com.tibafit.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.List;

public abstract class BaseController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        process(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        process(req, res);
    }

    protected void process(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        List<String> errorMsgs = new LinkedList<>();
        req.setAttribute("errorMsgs", errorMsgs);

        String action = req.getParameter("action");
        if (action == null || action.trim().isEmpty()) {
            sendBadRequest(res, "Action is missing");
            return;
        }

        try {
            Method method = this.getClass().getDeclaredMethod(action, HttpServletRequest.class, HttpServletResponse.class, List.class);
            method.setAccessible(true);
            method.invoke(this, req, res, errorMsgs);
        } catch (NoSuchMethodException e) {
            sendBadRequest(res, "Unknown action: " + action);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof ServletException) throw (ServletException) cause;
            if (cause instanceof IOException) throw (IOException) cause;
            throw new ServletException(cause);
        } catch (IllegalAccessException e) {
            throw new ServletException("Cannot access method: " + action, e);
        }
        System.out.println("action=" + action);

    }

    protected void sendBadRequest(HttpServletResponse res, String message) throws IOException {
        res.sendError(HttpServletResponse.SC_BAD_REQUEST, message);
    }
}
