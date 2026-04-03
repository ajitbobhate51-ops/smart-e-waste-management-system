package com.ewaste.controller;

import com.ewaste.model.RecyclingTip;
import com.ewaste.service.TipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tips")
@CrossOrigin(origins = "*")
public class TipController {

    @Autowired
    private TipService tipService;

    @GetMapping
    public ResponseEntity<?> getAllTips() {
        try {
            List<RecyclingTip> tips = tipService.getAllTips();
            return ResponseEntity.ok(tips);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}