package com.ewaste.controller;

import com.ewaste.model.*;
import com.ewaste.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private RequestService requestService;

    @Autowired
    private TipService tipService;

    @Autowired
    private ContactService contactService;

    // User Management
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Request Management
    @GetMapping("/requests")
    public ResponseEntity<?> getAllRequests() {
        try {
            List<EwasteRequest> requests = requestService.getAllRequests();
            return ResponseEntity.ok(requests);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/requests/{id}/status")
    public ResponseEntity<?> updateRequestStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            EwasteRequest request = requestService.updateRequestStatus(id, status);
            return ResponseEntity.ok(request);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Tips Management
    @PostMapping("/tips")
    public ResponseEntity<?> createTip(@RequestBody RecyclingTip tip) {
        try {
            RecyclingTip savedTip = tipService.createTip(tip);
            return ResponseEntity.ok(savedTip);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/tips/{id}")
    public ResponseEntity<?> updateTip(@PathVariable Long id, @RequestBody RecyclingTip tip) {
        try {
            RecyclingTip updatedTip = tipService.updateTip(id, tip);
            return ResponseEntity.ok(updatedTip);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/tips/{id}")
    public ResponseEntity<?> deleteTip(@PathVariable Long id) {
        try {
            tipService.deleteTip(id);
            return ResponseEntity.ok("Tip deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Contact Messages
    @GetMapping("/contacts")
    public ResponseEntity<?> getAllContacts() {
        try {
            List<Contact> contacts = contactService.getAllContacts();
            return ResponseEntity.ok(contacts);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Reports
    @GetMapping("/reports")
    public ResponseEntity<?> getReports() {
        try {
            Map<String, Object> reports = new HashMap<>();
            reports.put("totalUsers", userService.getAllUsers().size());
            reports.put("totalRequests", requestService.getAllRequests().size());
            reports.put("pendingRequests", requestService.getPendingRequestsCount());
            reports.put("completedRequests", requestService.getCompletedRequestsCount());
            reports.put("totalContacts", contactService.getAllContacts().size());

            return ResponseEntity.ok(reports);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}