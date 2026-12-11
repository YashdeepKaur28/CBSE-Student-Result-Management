package com.appsquadz;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserDao userDao;

    
    @RequestMapping(value = {"/", "/home"}, method = RequestMethod.GET)
    public String home(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        return "Index";
    }

    // ---------- LOGIN GET ----------
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String loginForm(@RequestParam(value = "registered", required = false) String registered,
                            @RequestParam(value = "username",   required = false) String username,
                            HttpServletRequest req,
                            Model model) {

        model.addAttribute("registered", "true".equals(registered));

        String savedUsername = "";
        String savedPassword = "";
        boolean rememberChecked = false;

        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie ck : cookies) {
                if ("username".equals(ck.getName())) {
                    savedUsername = ck.getValue();
                    rememberChecked = true;
                }
                if ("password".equals(ck.getName())) {
                    savedPassword = ck.getValue();
                }
            }
        }
        if (savedUsername.isEmpty() && username != null) {
            savedUsername = username;
        }

        model.addAttribute("savedUsername",   savedUsername);
        model.addAttribute("savedPassword",   savedPassword);
        model.addAttribute("rememberChecked", rememberChecked);

        return "Login";
    }

    // ---------- LOGIN POST ----------
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String loginSubmit(@RequestParam String username,
                              @RequestParam String password,
                              @RequestParam(value = "remember", required = false) String remember,
                              HttpServletRequest req,
                              HttpServletResponse res,
                              Model model) {
        try {
            if (userDao.validate(username, password)) {
                HttpSession session = req.getSession();
                session.setAttribute("loggedInUser", username);

                if ("yes".equals(remember)) {
                    Cookie ckUser = new Cookie("username", username);
                    Cookie ckPass = new Cookie("password", password);
                    ckUser.setMaxAge(7 * 24 * 60 * 60);
                    ckPass.setMaxAge(7 * 24 * 60 * 60);
                    ckUser.setPath("/");
                    ckPass.setPath("/");
                    res.addCookie(ckUser);
                    res.addCookie(ckPass);
                } else {
                    Cookie[] cookies = req.getCookies();
                    if (cookies != null) {
                        for (Cookie ck : cookies) {
                            if ("username".equals(ck.getName()) || "password".equals(ck.getName())) {
                                ck.setMaxAge(0);
                                ck.setPath("/");
                                res.addCookie(ck);
                            }
                        }
                    }
                }
                return "redirect:/home";
            }

            model.addAttribute("error", "Invalid username or password");
            model.addAttribute("savedUsername", username);
            return "Login";

        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
            model.addAttribute("savedUsername", username);
            return "Login";
        }
    }

    // ---------- REGISTER GET ----------
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String registerForm() {
        return "Register";
    }

    // ---------- REGISTER POST ----------
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(@RequestParam String username,
                           @RequestParam String password) {
        try {
            int rows = userDao.register(username, password);
            if (rows > 0) {
                return "redirect:/login?registered=true&username=" + username;
            }
            return "RegisterError";
        } catch (DuplicateKeyException e) {
            return "RegisterError";
        } catch (Exception e) {
            return "RegisterError";
        }
    }

    // ---------- LOGOUT ----------
    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logout(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login";
    }
}