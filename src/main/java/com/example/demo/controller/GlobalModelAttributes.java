package com.example.demo.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;


@ControllerAdvice
public class GlobalModelAttributes {

    private Authentication auth() {
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        if (a == null || a instanceof AnonymousAuthenticationToken || !a.isAuthenticated()) {
            return null;
        }
        return a;
    }

    private boolean hasRole(String role) {
        Authentication a = auth();
        return a != null && a.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equals(role));
    }

    @ModelAttribute("loggedIn")
    public boolean loggedIn() {
        return auth() != null;
    }

    @ModelAttribute("isAdmin")
    public boolean isAdmin() {
        return hasRole("ROLE_ADMIN");
    }

    @ModelAttribute("isTeacher")
    public boolean isTeacher() {
        return hasRole("ROLE_TEACHER");
    }

    @ModelAttribute("displayName")
    public String displayName() {
        Authentication a = auth();
        return a == null ? "" : a.getName();
    }

    @ModelAttribute("currentPath")
    public String currentPath(HttpServletRequest request) {
        return request.getRequestURI();
    }
}
