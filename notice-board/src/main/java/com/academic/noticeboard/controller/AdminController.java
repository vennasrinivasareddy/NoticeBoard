package com.academic.noticeboard.controller;

import com.academic.noticeboard.model.Notice;
import com.academic.noticeboard.model.User;
import com.academic.noticeboard.service.NoticeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final NoticeService noticeService;

    public AdminController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    private boolean isAdmin(HttpSession session) {
        Object obj = session.getAttribute("loggedUser");
        return obj instanceof User && "ADMIN".equals(((User) obj).getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("total", noticeService.total());
        model.addAttribute("published", noticeService.published());
        model.addAttribute("pinned", noticeService.pinned());
        model.addAttribute("academic", noticeService.academic());
        model.addAttribute("notices", noticeService.getAll());
        model.addAttribute("loggedUser", session.getAttribute("loggedUser"));
        return "admin-dashboard";
    }

    @GetMapping("/notices/new")
    public String newNotice(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        Notice notice = new Notice();
        notice.setPublished(true);
        notice.setPriority("MEDIUM");
        notice.setCategory("Academic");
        model.addAttribute("notice", notice);
        model.addAttribute("pageTitle", "Create Notice");
        return "notice-form";
    }

    @PostMapping("/notices/save")
    public String save(@ModelAttribute Notice notice, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        User user = (User) session.getAttribute("loggedUser");
        notice.setAuthor(user.getFullName());

        if (notice.getId() != null) {
            Notice existing = noticeService.findById(notice.getId());
            notice.setPublishedAt(existing.getPublishedAt());
        }

        noticeService.save(notice);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/notices/edit/{id}")
    public String edit(@PathVariable Long id, HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("notice", noticeService.findById(id));
        model.addAttribute("pageTitle", "Edit Notice");
        return "notice-form";
    }

    @PostMapping("/notices/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        noticeService.delete(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/notices/toggle-pin/{id}")
    public String togglePin(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        Notice notice = noticeService.findById(id);
        notice.setPinned(!notice.isPinned());
        noticeService.save(notice);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/notices/toggle-publish/{id}")
    public String togglePublish(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        Notice notice = noticeService.findById(id);
        notice.setPublished(!notice.isPublished());
        noticeService.save(notice);
        return "redirect:/admin/dashboard";
    }
}
