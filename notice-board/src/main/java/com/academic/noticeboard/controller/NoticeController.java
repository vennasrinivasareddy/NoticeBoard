package com.academic.noticeboard.controller;

import com.academic.noticeboard.model.Notice;
import com.academic.noticeboard.model.User;
import com.academic.noticeboard.service.NoticeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notices")
public class NoticeController {

    private final NoticeService noticeService;

    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    private boolean loggedIn(HttpSession session) {
        return session.getAttribute("loggedUser") != null;
    }

    @GetMapping
    public String notices(@RequestParam(required = false) String keyword,
                          @RequestParam(required = false) String category,
                          HttpSession session,
                          Model model) {
        if (!loggedIn(session)) return "redirect:/login";

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("notices", noticeService.search(keyword));
        } else if (category != null && !category.isBlank()) {
            model.addAttribute("notices", noticeService.byCategory(category));
        } else {
            model.addAttribute("notices", noticeService.getActiveNotices());
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("loggedUser", session.getAttribute("loggedUser"));
        return "notices";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, HttpSession session, Model model) {
        if (!loggedIn(session)) return "redirect:/login";

        model.addAttribute("notice", noticeService.findById(id));
        model.addAttribute("loggedUser", session.getAttribute("loggedUser"));
        return "notice-details";
    }
}
