package com.gym.controller;

import com.gym.model.Membership;
import com.gym.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("memberships", membershipService.getAllMemberships());
        return "index";
    }

    @PostMapping("/register")
    public String registerMembership(@RequestParam String memberName, @RequestParam String type) {
        membershipService.createMembership(memberName, type);
        return "redirect:/";
    }

    @PostMapping("/renew/{id}")
    public String renewMembership(@PathVariable Long id, Model model) {
        double cost = membershipService.renewMembership(id);
        return "redirect:/";
    }

    @PostMapping("/attendance/{id}")
    public String trackAttendance(@PathVariable Long id) {
        membershipService.trackAttendance(id);
        return "redirect:/";
    }
}